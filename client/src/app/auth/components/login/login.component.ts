import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent implements OnInit {
  loginForm!: FormGroup;
  errorMessage: string | null = null;
  successMessage: string | null = null;

  constructor(
    private formBuilder: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loginForm = this.formBuilder.group({
      username: ['', [Validators.required, Validators.pattern(/^[a-zA-Z0-9]+$/)]],
      password: ['', [Validators.required, Validators.minLength(8),
        Validators.pattern(/^(?=.*[A-Z])(?=.*\d).+$/)]]
    });
  }

  onSubmit(): void {
    if (this.loginForm.invalid) {
      this.errorMessage = 'Please fill out all fields correctly.';
      this.successMessage = null;
      return;
    }
    this.authService.login(this.loginForm.value).subscribe({
      next: response => {
        const keys = { token: 'token', role: 'role', userId: 'user_id', doctorId: 'doctor_id', patientId: 'patient_id' };
        this.authService.logout();
        Object.entries(keys).forEach(([field, key]) => {
          if (response[field] != null) {
            localStorage.setItem(key, response[field]);
          }
        });
        this.successMessage = 'Login successful!';
        this.errorMessage = null;
        this.router.navigate(['/mediconnect']);
      },
      error: err => {
        this.errorMessage = typeof err.error === 'string' && err.error
          ? err.error : 'Invalid username or password.';
        this.successMessage = null;
      }
    });
  }
}