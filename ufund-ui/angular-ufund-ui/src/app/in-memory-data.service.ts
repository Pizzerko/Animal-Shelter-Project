import { Injectable } from '@angular/core';
import { InMemoryDbService } from 'angular-in-memory-web-api';
import { Need } from './need';

@Injectable({
  providedIn: 'root'
})
export class InMemoryDataService {
  createDb() {
    const needs = [
      { id: 11, name: 'Food', quantity: 10, cost: 50.00 },
      { id: 12, name: 'Water', quantity: 20, cost: 25.00 },
      { id: 13, name: 'Shelter', quantity: 30, cost: 100.00 },
      { id: 14, name: 'Clothing', quantity: 40, cost: 75.00 },
      { id: 15, name: 'Transportation', quantity: 50, cost: 150.00 },
      { id: 16, name: 'Education', quantity: 60, cost: 200.00 },
      { id: 17, name: 'Healthcare', quantity: 70, cost: 250.00 },
      { id: 18, name: 'Utilities', quantity: 80, cost: 300.00 },
      { id: 19, name: 'Childcare', quantity: 90, cost: 350.00 },
      { id: 20, name: 'Insurance', quantity: 100, cost: 400.00 }
    ];
    return {needs};
  }

  genId(needs: Need[]): number {
    return needs.length > 0 ? Math.max(...needs.map(need => need.id)) + 1 : 11;
  }

  constructor() { }
}
