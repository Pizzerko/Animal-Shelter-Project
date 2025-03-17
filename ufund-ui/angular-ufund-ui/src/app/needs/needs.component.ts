import { Component } from '@angular/core';
import { Need } from '../need';
import { NeedService } from '../need.service';

@Component({
  selector: 'app-needs',
  standalone: false,
  templateUrl: './needs.component.html',
  styleUrl: './needs.component.css'
})
export class NeedsComponent {
  needs: Need[] = [];

  constructor(private needService: NeedService) { }

  selectedNeed?: Need;
  onSelect(need: Need): void {
    this.selectedNeed = need;
  }

  getNeeds(): void {
    this.needService.getNeeds()
      .subscribe(needs => this.needs = needs);
  }

  ngOnInit() {
    this.getNeeds();
  }
}
