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
  private userUrl = 'http://localhost:8080/users';  // URL to user API

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
  };

  constructor(private http: HttpClient, private messageService: MessageService) { }

  /** GET needs from basket */
  getNeeds(username: string | null): Observable<Need[]> {
    const url = `${this.basketUrl}/${username}`;
    return this.http.get<Need[]>(url).pipe(
      tap(_ => this.log('Fetched basket needs')),
      catchError(this.handleError<Need[]>('getNeeds', []))
    );
  }

  /** DELETE: delete all needs from the basket */
  // This should delete all the needs now from username's basket -AJ
  deleteAllNeeds(username: string | null): Observable<any> {
    const url = `${this.basketUrl}/${username}/deleteAll`;
    return this.http.delete(url, this.httpOptions).pipe(
        tap(_ => this.log(`Deleted all needs from user ${username}'s basket`)),
        tap(_ => this.log(`User ${username} has checked out.`)),
        catchError(this.handleError<any>('deleteAllNeeds'))
    );
  }

  /** PUT: Updates the quantity of need on the server during checkout */
  checkoutNeed(need: Need): Observable<any> {
    const url = `${this.cupboardUrl}/checkout/${need.id}`;
    return this.http.put(url, need, this.httpOptions).pipe(
      tap(_ => this.log(`Updated need id=${need.id}`)),
      catchError(this.handleError<any>('checkoutNeed'))
    );
  }

  /** PUT: Updates the contribution of the user on the server */
  updateContribution(username: string | null, contribution: Number): Observable<any> {
    const url = `${this.userUrl}/${username}`;
    return this.http.put(url, { contribution }, this.httpOptions).pipe(
      tap(_ => this.log(`Updated contribution for user ${username}`)),
      catchError(this.handleError<any>('updateContribution'))
    );
  }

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
