export class UserRegistrationDTO {
  constructor(
    public username: string,
    public password: string,
    public role: string,
    public fullName: string,
    public contactNumber: string,
    public email: string,
    public specialty?: string,
    public yearsOfExperience?: number,
    public dateOfBirth?: Date,
    public address?: string
  ) {}

  logAttributes(): void {
    console.log('username:', this.username);
    console.log('password:', this.password);
    console.log('role:', this.role);
    console.log('fullName:', this.fullName);
    console.log('contactNumber:', this.contactNumber);
    console.log('email:', this.email);
    console.log('specialty:', this.specialty);
    console.log('yearsOfExperience:', this.yearsOfExperience);
    console.log('dateOfBirth:', this.dateOfBirth);
    console.log('address:', this.address);
  }
}