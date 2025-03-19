import { Component } from '@angular/core';
import { AuthService } from './auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  standalone: false,
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'Animal Shelter UFund';
  username: string | null = null;

  constructor(private authService: AuthService, private router: Router) {
    this.username = this.authService.getRole();
  }

  ngOnInit() {
    this.username = this.authService.getCurrentUser();
  }

  logout(): void {
    this.authService.logout().subscribe(
      response => {
        this.router.navigate(['/login']);
      },
      error => {
        console.error('Error logging out');
      }
    );
  }


  isLoggedIn(): boolean {
    return this.authService.isLoggedIn();
  }

  isAdmin(): boolean {
    return this.authService.getRole() === 'admin';
  }
}
