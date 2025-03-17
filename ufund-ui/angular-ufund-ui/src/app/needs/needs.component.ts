import { Component } from '@angular/core';
import { Need } from '../need';
import { NEEDS } from '../mock-needs';

@Component({
  selector: 'app-needs',
  standalone: false,
  templateUrl: './needs.component.html',
  styleUrl: './needs.component.css'
})
export class NeedsComponent {
  needs = NEEDS;

  selectedNeed?: Need;
  onSelect(need: Need): void {
    this.selectedNeed = need;
  }
}
