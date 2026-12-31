import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { User } from '../../mediconnect/models/User';
import { UserRegistrationDTO } from '../../mediconnect/models/UserRegistrationDTO';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private loginUrl = `${environment.apiUrl}`;

  constructor(private http: HttpClient) {}

  login(user: Partial<User>): Observable<{ [key: string]: string }> {
    return this.http.post<{ [key: string]: string }>(`${this.loginUrl}/user/login`, user);
  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }

  getRole(): string | null {
    return localStorage.getItem('role');
  }

  logout(): void {
    ['token', 'role', 'user_id', 'doctor_id', 'patient_id']
      .forEach(key => localStorage.removeItem(key));
  }

  createUser(user: UserRegistrationDTO): Observable<any> {
    return this.http.post<any>(`${this.loginUrl}/user/register`, user);
  }
}