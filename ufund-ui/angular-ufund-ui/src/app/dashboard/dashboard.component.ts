import { Component } from '@angular/core';
import { Need } from '../need.model';
import { NeedService } from '../need.service';
import { AuthService } from '../auth.service';
import { BasketService } from '../basket.service';

@Component({
  selector: 'app-dashboard',
  standalone: false,
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent {
  needs: Need[] = [];
  topNeeds: Need[] = [];
  username: string | null = null;

  constructor(private needService: NeedService, private authService: AuthService, private basketService: BasketService) { }

  ngOnInit() {
    this.getNeeds();
    this.username = this.authService.getCurrentUser();
  }

  getNeeds(): void {
    this.needService.getNeeds()
      .subscribe(needs => {
        this.needs = needs
        this.topNeeds = needs.slice(0, 4);
      });
  }

  isAdmin(): boolean {
    return this.authService.getRole() === 'admin';
  }

  addNeedToBasket(id: number, quantity: number | undefined): void {
    if (this.username && quantity !== undefined && quantity > 0) {
      this.basketService.addNeed(this.username, id, quantity).subscribe(() => {
        // Optionally, you can refresh the needs list or show a success message
      });
    }
  }

}
