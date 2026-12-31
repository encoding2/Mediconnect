import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { AuthRoutingModule } from './auth-routing.module';
import { AuthComponent } from './auth.component';
import { LoginComponent } from './components/login/login.component';
import { LogoutComponent } from './components/logout/logout.component';
import { RegistrationComponent } from './components/registration/registration.component';

@NgModule({
  declarations: [AuthComponent, LoginComponent, RegistrationComponent, LogoutComponent],
  imports: [CommonModule, ReactiveFormsModule, AuthRoutingModule],
  exports: [LogoutComponent]
})
export class AuthModule {}