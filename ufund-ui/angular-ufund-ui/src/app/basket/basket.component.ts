import { Component , OnInit} from '@angular/core';
import { AuthService } from '../auth.service';
import { BasketService } from '../basket.service';
import { BasketNeed } from '../BasketNeed';

@Component({
  selector: 'app-basket',
  standalone: false,
  templateUrl: './basket.component.html',
  styleUrl: './basket.component.css'
})
export class BasketComponent {
    basketNeeds: BasketNeed[] = [];
    username: string | null = null;
    

    constructor(private basketService: BasketService, private authService: AuthService) { }

    ngOnInit(): void {
      this.username = this.authService.getCurrentUser();
      if (this.username) {
        this.getNeeds(this.username);
      }
    }

    getNeeds(username: string): void {
      this.basketService.getNeeds(username).subscribe(needs =>
        this.basketNeeds = needs)
    }

    deleteNeed(id: number): void {
      if(this.username) {
        this.basketService.deleteNeed(this.username, id).subscribe(() => {
          this.basketNeeds = this.basketNeeds.filter(n => n.id !== id); //creates a new array without the need matching the deleted id
        });
      }
    }

    

}
