import { Component } from '@angular/core';

@Component({
  selector: 'app-patientcreate',
  templateUrl: './patientcreate.component.html',
  styleUrls: ['./patientcreate.component.scss']
})
export class PatientCreateComponent {
  patient = this.emptyPatient();
  successMessage: string | null = null;
  errorMessage: string | null = null;

  onSubmit(): void {
    if (this.isFormValid()) {
      console.log('Patient:', this.patient);
      this.successMessage = 'Patient has been successfully created!';
      this.errorMessage = null;
      this.patient = this.emptyPatient();
    } else {
      this.errorMessage = 'Please fill out all fields correctly.';
      this.successMessage = null;
    }
  }

  isFormValid(): boolean {
    const p = this.patient;
    return p.patientId > 0
      && p.fullName.trim().length >= 2
      && !!p.dateOfBirth
      && /^\d{10}$/.test(p.contactNumber)
      && /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(p.email)
      && p.address.trim().length >= 5;
  }

  resetForm(): void {
    this.patient = this.emptyPatient();
    this.successMessage = null;
    this.errorMessage = null;
  }

  private emptyPatient() {
    return { patientId: 0, fullName: '', dateOfBirth: '', contactNumber: '', email: '', address: '' };
  }
}