import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private loginUrl = 'http://localhost:8080/users/login';
  private logoutUrl = 'http://localhost:8080/users/logout';
  private currentUser: string | null = null;
  private currentRole: string | null = null;

  constructor(private http: HttpClient) { }

  login(username: string, password: string): Observable<any> {
    const headers = new HttpHeaders({ 'Content-Type': 'application/json' });
    return this.http.post<any>(this.loginUrl, { username, password }, { headers })
      .pipe(
        tap(response => {
          if (response && response.token) {
            localStorage.setItem('token', response.token);
            this.currentUser = username;
            localStorage.setItem('currentUser', this.currentUser);
            this.currentRole = response.role;
            if (this.currentRole) {
              localStorage.setItem('currentRole', this.currentRole);
            }
          }
        })
      );
  }

  logout(): Observable<any> {
    return this.http.post<any>(this.logoutUrl, {})
      .pipe(
        tap(() => {
            localStorage.removeItem('token');
            localStorage.removeItem('currentUser');
            localStorage.removeItem('currentRole');
            this.currentUser = null;
            this.currentRole = null;
            localStorage.clear();
        })
      );
  }

  isLoggedIn(): boolean {
    return localStorage.getItem('token') ? true : false;
  }

  getCurrentUser(): string | null {
    if (this.isLoggedIn()) {
      this.currentUser = localStorage.getItem('currentUser');
    }
    return this.currentUser;
  }

  getRole(): string | null {
    if (!this.currentRole) {
      this.currentRole = localStorage.getItem('currentRole');
    }
    return this.currentRole;
  }

}