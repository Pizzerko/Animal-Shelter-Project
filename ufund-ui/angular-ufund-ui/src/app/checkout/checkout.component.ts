import { Component } from '@angular/core';
import { AuthService } from '../auth.service';
import { BasketNeed } from '../BasketNeed';
import { CheckoutService } from '../checkout.service';

@Component({
  selector: 'app-checkout',
  standalone: false,
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.css'
})
export class CheckoutComponent {
  basketNeeds: BasketNeed[] = [];
  username: string | null = null;

  constructor(private checkoutService: CheckoutService, private authService: AuthService) { }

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
  getNeeds(username: string | null): void {
    this.checkoutService.getNeeds(username).subscribe(needs =>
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
  // This should update the needs in the cupboard and then delete them all from basket (I pray) -AJ
  checkout(username: string | null): void {
    // Update the cupboard with the new quantities of needs
    for (const need of this.basketNeeds) {
      this.checkoutService.checkoutNeed(need).subscribe(() => {});
    }

    // Save the purchase information to the database (not implemented yet)
    const totalCost = this.getTotalCost();
    this.checkoutService.updateContribution(username, totalCost).subscribe(() => {});

    // Delete all needs from the basket
    this.checkoutService.deleteAllNeeds(username).subscribe(() => {});

    // Reload the webpage somehow
    this.getNeeds(username);
    window.location.reload();
  }
}
