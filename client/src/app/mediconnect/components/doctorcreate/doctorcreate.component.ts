
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-doctorcreate',
  templateUrl: './doctorcreate.component.html',
  styleUrls: ['./doctorcreate.component.scss']
})
export class DoctorCreateComponent implements OnInit {
  doctorForm!: FormGroup;
  successMessage: string | null = null;
  errorMessage: string | null = null;

  constructor(private formBuilder: FormBuilder) {}

  ngOnInit(): void {
    this.doctorForm = this.formBuilder.group({
      doctorId: [null, [Validators.required, Validators.min(1)]],
      fullName: ['', [Validators.required, Validators.minLength(2)]],
      specialty: ['', Validators.required],
      contactNumber: ['', [Validators.required, Validators.pattern(/^\d{10}$/)]],
      email: ['', [Validators.required, Validators.email]],
      yearsOfExperience: [null, [Validators.required, Validators.min(1)]]
    });
  }

  onSubmit(): void {
    if (this.doctorForm.valid) {
      console.log('Doctor:', this.doctorForm.value);
      this.successMessage = 'Doctor has been successfully created!';
      this.errorMessage = null;
      this.doctorForm.reset();
    } else {
      this.errorMessage = 'Please fill out all fields correctly.';
      this.successMessage = null;
    }
  }

  resetForm(): void {
    this.doctorForm.reset();
    this.successMessage = null;
    this.errorMessage = null;
  }
}