
import { Clinic } from './Clinic';
import { Patient } from './Patient';

export class Appointment {
  constructor(
    public appointmentId: number,
    public patient: Patient,
    public clinic: Clinic,
    public appointmentDate: Date,
    public status: string,
    public purpose: string
  ) {}

  logAttributes(): void {
    console.log('appointmentId:', this.appointmentId);
    console.log('patient:', this.patient);
    console.log('clinic:', this.clinic);
    console.log('appointmentDate:', this.appointmentDate);
    console.log('status:', this.status);
    console.log('purpose:', this.purpose);
  }
}