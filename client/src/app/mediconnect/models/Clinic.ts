import { Doctor } from './Doctor';

export class Clinic {
  constructor(
    public clinicId: number,
    public clinicName: string,
    public location: string,
    public contactNumber: string,
    public establishedYear: number,
    public doctor: Doctor
  ) {}

  logAttributes(): void {
    console.log('clinicId:', this.clinicId);
    console.log('clinicName:', this.clinicName);
    console.log('location:', this.location);
    console.log('contactNumber:', this.contactNumber);
    console.log('establishedYear:', this.establishedYear);
    console.log('doctor:', this.doctor);
  }
}