import { Component } from '@angular/core';
import { AuthService } from '../auth.service';
import { BasketService } from '../basket.service';
import { BasketNeed } from '../BasketNeed';
import { NeedService } from '../need.service';

@Component({
  selector: 'app-checkout',
  standalone: false,
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.css'
})
export class CheckoutComponent {
  basketNeeds: BasketNeed[] = [];
  username: string | null = null;

  constructor(private basketService: BasketService, private authService: AuthService) { }

  ngOnInit(): void {
    this.username = this.authService.getCurrentUser();
    if (this.username) {
      this.getNeeds(this.username);
    }
  }

  /**
   * getNeeds - Fetches the needs of the user from the basket service.
   * @param username - The username of the user whose needs are to be fetched.
   * This method retrieves the needs of the user from the basket service and assigns them to the basketNeeds property.
   */
  getNeeds(username: string): void {
    this.basketService.getNeeds(username).subscribe(needs =>
      this.basketNeeds = needs)
  }

  /**
   * getTotalCost - Calculates the total cost of the user's needs.
   * @returns The total cost of the user's needs.
   */
  getTotalCost(): number {
    return this.basketNeeds.reduce((total, need) => total + (need.cost * need.quantity), 0);
  }

  /**
   * checkout - Initiates the checkout process for the user's needs.
   * @param username - The username of the user whose needs are to be checked out.
   * This method calls the checkout service to delete all the needs from the user's basket, then tallys the total cost of the needs and saves that information to the database.
   * It also updates the cupboard to refelect the purchase of needs from the user basket.
   */
  // Very much still a work in progress, rn it does literally nothing -AJ
  checkout(username: string): void {
    this.basketService.deleteAllNeeds(username).subscribe(() => {
      const totalCost = this.getTotalCost();
      // Save the purchase information to the database (not implemented yet)
      console.log(`Total cost of needs: ${totalCost}`);
      console.log(`User ${username} has checked out.`);
      // Update the cupboard to reflect the purchase, only needs to update quantity in cupboard (not implemented yet)
    });
  }
}
