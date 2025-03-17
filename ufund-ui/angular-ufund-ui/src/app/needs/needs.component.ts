import { Component } from '@angular/core';
import { Need } from '../need';

@Component({
  selector: 'app-needs',
  standalone: false,
  templateUrl: './needs.component.html',
  styleUrl: './needs.component.css'
})
export class NeedsComponent {
  need: Need = {
    id: 1,
    name: 'Apple',
    quantity: 20,
    cost: 2.00
  };
}
