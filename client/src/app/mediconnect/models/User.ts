
export class User {
  constructor(
    public userId: number,
    public username: string,
    public password: string,
    public role: string,
    public patientId?: number,
    public doctorId?: number
  ) {}

  logAttributes(): void {
    console.log('userId:', this.userId);
    console.log('username:', this.username);
    console.log('password:', this.password);
    console.log('role:', this.role);
    console.log('patientId:', this.patientId);
    console.log('doctorId:', this.doctorId);
  }
}