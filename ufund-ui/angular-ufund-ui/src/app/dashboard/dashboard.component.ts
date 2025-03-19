import { Component } from '@angular/core';
import { Need } from '../need';
import { NeedService } from '../need.service';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-dashboard',
  standalone: false,
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent {
  needs: Need[] = [];

  constructor(private needService: NeedService, private authService: AuthService) { }

  ngOnInit() {
    this.getNeeds();
  }

  getNeeds(): void {
    this.needService.getNeeds()
      .subscribe(needs => this.needs = needs.slice(0, 4));
  }

  isAdmin(): boolean {
    return this.authService.getRole() === 'admin';
  }
}
