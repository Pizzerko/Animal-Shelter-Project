import { Component } from '@angular/core';
import { Need } from '../need';
import { NeedService } from '../need.service';
import { MessageService } from '../message.service';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-needs',
  standalone: false,
  templateUrl: './needs.component.html',
  styleUrl: './needs.component.css'
})
export class NeedsComponent {
  needs: Need[] = [];

  constructor(private needService: NeedService, private messageService: MessageService, private authService: AuthService) { }

  getNeeds(): void {
    this.needService.getNeeds()
      .subscribe(needs => this.needs = needs);
  }

  add(name: string, quantity_str: string, cost_str: string): void {
    // trims to avoid empty strings
    name = name.trim();
    quantity_str = quantity_str.trim();
    let quantity: number;
    quantity = Number(quantity_str);
    cost_str = cost_str.trim();
    let cost: number;
    cost = Number(cost_str);
    if (!name || !quantity_str || !cost_str) { return; }

    this.needService.addNeed({ id: 0, name, quantity, cost } as Need)
      .subscribe(need => {
        this.needs.push(need);
      });
  }

  delete(need: Need): void {
    this.needs = this.needs.filter(n => n !== need);
    this.needService.deleteNeed(need.id).subscribe();
  }

  ngOnInit() {
    this.getNeeds();
  }

  isAdmin(): boolean {
    return this.authService.getRole() === 'admin';
  }

}
