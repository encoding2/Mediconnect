import { Injectable } from '@angular/core';
import { HttpEvent, HttpHandler, HttpInterceptor, HttpRequest } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth/services/auth.service';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {
  constructor(private authService: AuthService) {}

  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    const isAuthCall = /\/user\/(login|register)$/.test(req.url);
    if (isAuthCall) {
      return next.handle(req.clone({ url: req.url.replace(/\/user\/(login|register)$/, '/auth/$1') }));
    }
    const token = this.authService.getToken();
    return next.handle(token
      ? req.clone({ setHeaders: { Authorization: `Bearer ${token}` } })
      : req);
  }
}