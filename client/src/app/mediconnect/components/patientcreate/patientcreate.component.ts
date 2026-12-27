import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Patient } from '../../models/Patient';

@Component({
  selector: 'app-patientcreate',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './patientcreate.component.html',
  styleUrls: ['./patientcreate.component.scss']
})
export class PatientCreateComponent {
  patient: Patient = this.emptyPatient();
  successMessage = '';
  errorMessage = '';

  onSubmit(): void {
    if (this.isFormValid()) {
      this.successMessage = 'Patient created successfully!';
      this.errorMessage = '';
      this.patient.logAttributes();
    } else {
      this.errorMessage = 'Please fill in all fields correctly.';
      this.successMessage = '';
    }
  }

  isFormValid(): boolean {
    const p = this.patient;
    return p.patientId > 0
      && !!p.fullName.trim()
      && !!p.dateOfBirth
      && /^\d{10}$/.test(p.contactNumber)
      && /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(p.email)
      && !!p.address.trim();
  }

  resetForm(): void {
    this.patient = this.emptyPatient();
    this.successMessage = '';
    this.errorMessage = '';
  }

  private emptyPatient(): Patient {
    return new Patient(0, '', null as unknown as Date, '', '', '');
  }
}