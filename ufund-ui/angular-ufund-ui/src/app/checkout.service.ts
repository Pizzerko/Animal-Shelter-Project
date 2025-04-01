import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { tap, catchError } from 'rxjs/operators';
import { MessageService } from './message.service';
import { Need } from './need';

@Injectable({
  providedIn: 'root'
})
export class CheckoutService {
  private basketUrl = 'http://localhost:8080/basket';  // URL to basket API
  private cupboardUrl = 'http://localhost:8080/cupboard';  // URL to cupboard API

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
  };

  constructor(private http: HttpClient, private messageService: MessageService) { }

  /** GET needs from basket */
  getNeeds(username: string): Observable<Need[]> {
    const url = `${this.basketUrl}/${username}`;
    return this.http.get<Need[]>(url).pipe(
      tap(_ => this.log('fetched basket needs')),
      catchError(this.handleError<Need[]>('getNeeds', []))
    );
  }

  /** DELETE: delete all needs from basket */
  // I'm not sure if this is the final implemetation I want, cause we need to log the purchase and update the cupboard before we lose the needs in the basket -AJ
  deleteAllNeeds(username: string): Observable<any> {
    const url = `${this.basketUrl}/${username}`;
    return this.http.delete(url, this.httpOptions).pipe(
      tap(_ => this.log(`deleted all needs from user ${username}'s basket`)),
      catchError(this.handleError<any>('deleteAllNeeds'))
    );
  }

  /** POST: Updates the qunatity of affected needs in the cupboard */
  // I'm not sure what I'm gonna do here, I'm just leaving it here as a placeholder for now -AJ

  /** Log a CheckoutService message with MessageService */
  private log(message: string) {
    this.messageService.add(`CheckoutService: ${message}`);
  }

  /** General handler for errors */
  private handleError<T>(operation = 'operation', result?: T) {
    return (error: any): Observable<T> => {
      console.error(error); // log to console instead
      this.log(`${operation} failed: ${error.message}`);
      return of(result as T);
    };
  }
}
