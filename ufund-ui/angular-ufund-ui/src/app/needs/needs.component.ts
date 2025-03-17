import { Component } from '@angular/core';
import { Need } from '../need';
import { NeedService } from '../need.service';
import { MessageService } from '../message.service';

@Component({
  selector: 'app-needs',
  standalone: false,
  templateUrl: './needs.component.html',
  styleUrl: './needs.component.css'
})
export class NeedsComponent {
  needs: Need[] = [];

  constructor(private needService: NeedService, private messageService: MessageService) { }

  getNeeds(): void {
    this.needService.getNeeds()
      .subscribe(needs => this.needs = needs);
  }

  add(name: string): void {
    name = name.trim();
    if (!name) { return; }
    this.needService.addNeed({ name } as Need)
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
}
