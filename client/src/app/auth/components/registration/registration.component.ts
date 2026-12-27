import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-registration',
  templateUrl: './registration.component.html',
  styleUrls: ['./registration.component.scss']
})
export class RegistrationComponent implements OnInit {
  registrationForm!: FormGroup;
  successMessage: string | null = null;
  errorMessage: string | null = null;
  selectedRole: string | null = null;

  constructor(private formBuilder: FormBuilder) {}

  ngOnInit(): void {
    const required = [Validators.required, Validators.pattern(/.*\S.*/)];
    this.registrationForm = this.formBuilder.group({
      username: ['', [Validators.required, Validators.pattern(/^[a-zA-Z0-9]+$/)]],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.pattern(/^(?=.*[A-Z])(?=.*\d).{8,}$/)]],
      role: ['', Validators.required],
      fullName: ['', required],
      contactNumber: ['', [Validators.required, Validators.pattern(/^\d{10}$/)]],
      specialty: [''],
      yearsOfExperience: [null],
      dateOfBirth: [null],
      address: ['']
    });

    this.registrationForm.get('role')?.valueChanges.subscribe(role => {
      this.selectedRole = role;
      const doctor = role === 'DOCTOR';
      const patient = role === 'PATIENT';
      const rules = {
        specialty: doctor ? required : [],
        yearsOfExperience: doctor ? [Validators.required, Validators.min(0)] : [],
        dateOfBirth: patient ? [Validators.required] : [],
        address: patient ? required : []
      };
      Object.entries(rules).forEach(([name, validators]) => {
        const control = this.registrationForm.get(name);
        control?.setValidators(validators);
        control?.updateValueAndValidity();
      });
    });
  }

  onRoleChange(event: Event): void {
    this.selectedRole = (event.target as HTMLSelectElement).value;
    if (this.selectedRole === 'DOCTOR') {
      this.registrationForm.patchValue({ dateOfBirth: null, address: '' });
    } else {
      this.registrationForm.patchValue({ specialty: '', yearsOfExperience: null });
    }
  }

  onSubmit(): void {
    if (this.registrationForm.valid) {
      this.successMessage = 'Registration successful!';
      this.errorMessage = null;
      this.resetForm();
    } else {
      this.errorMessage = 'Please fill out all fields correctly.';
      this.successMessage = null;
    }
  }

  resetForm(): void {
    this.registrationForm.reset({
      username: '', email: '', password: '', role: '', fullName: '',
      contactNumber: '', specialty: '', yearsOfExperience: null,
      dateOfBirth: null, address: ''
    });
  }
}