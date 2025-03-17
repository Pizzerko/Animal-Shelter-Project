import { Injectable } from '@angular/core';
import { Need } from './need';
import { NEEDS } from './mock-needs';
import { Observable, of } from 'rxjs';
import { MessageService } from './message.service';

@Injectable({
  providedIn: 'root'
})
export class NeedService {
  getNeeds(): Observable<Need[]> {
    this.messageService.add('NeedService: fetched needs');
    return of(NEEDS);
  }

  getNeed(id: number): Observable<Need> {
    this.messageService.add(`NeedService: fetched need id=${id}`);
    return of(NEEDS.find(need => need.id === id)!);
  }

  constructor(private messageService: MessageService) { }
}
