import { Clinic } from './Clinic';
import { Doctor } from './Doctor';

export class User {
  constructor(
    public userId: number,
    public username: string,
    public password: string,
    public role: string,
    public doctor?: Doctor,
    public clinic?: Clinic
  ) {}

  logAttributes(): void {
    console.log('userId:', this.userId);
    console.log('username:', this.username);
    console.log('password:', this.password);
    console.log('role:', this.role);
    console.log('doctor:', this.doctor);
    console.log('clinic:', this.clinic);
  }
}