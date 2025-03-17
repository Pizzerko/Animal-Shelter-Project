import { Injectable } from '@angular/core';
import { Need } from './need';
import { NEEDS } from './mock-needs';
import { Observable, of } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class NeedService {
  getNeeds(): Observable<Need[]> {
    return of(NEEDS);
  }

  constructor() { }
}
