import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { tap, catchError } from 'rxjs/operators';
import { MessageService } from './message.service';
import { Need } from './need';

@Injectable({
  providedIn: 'root'
})
export class BasketService {
  private basketUrl = 'http://localhost:8080/basket';  // URL to basket API

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
  };

  constructor(private http: HttpClient, private messageService: MessageService) { }

  /** GET needs from the basket */
  getNeeds(username: string): Observable<Need[]> {
    const url = `${this.basketUrl}/${username}`;
    return this.http.get<Need[]>(url).pipe(
       tap(_ => this.log('fetched basket needs')),
       catchError(this.handleError<Need[]>('getNeeds', []))
    );
  }

  /** PUT: add a need to the basket */
  addNeed(username: string, id: number, num: number): Observable<any> {
    const url = `${this.basketUrl}/${username}/${id}?num=${num}`;
    return this.http.put(url, {}, this.httpOptions).pipe(
        tap(_ => this.log(`added need id=${id} for user ${username}'s basket`)),
        catchError(this.handleError<any>('addNeed'))
    );
  }

  /** DELETE: delete a need from the basket */
  deleteNeed(username: string, id: number): Observable<any> {
    const url = `${this.basketUrl}/${username}/${id}`;
    return this.http.delete(url, this.httpOptions).pipe(
        tap(_ => this.log(`deleted need id=${id} from user ${username}'s basket`)),
        catchError(this.handleError<any>('deleteNeed'))
    );
  }

  /** DELETE: delete all needs from the basket */
  // This does not do anything as far as I can tell as of rn -AJ
  deleteAllNeeds(username: string): Observable<any> {
    const url = `${this.basketUrl}/${username}/deleteAll`;
    return this.http.delete(url, this.httpOptions).pipe(
        tap(_ => this.log(`deleted all needs from user ${username}'s basket`)),
        catchError(this.handleError<any>('deleteAllNeeds'))
    );
  }

    /** Log a BasketService message with the MessageService */
    private log(message: string) {
        this.messageService.add(`BasketService: ${message}`);
    }

    private handleError<T>(operation = 'operation', result?: T) {
        return (error: any): Observable<T> => {
          console.error(error); // log to console instead
          this.log(`${operation} failed: ${error.message}`);
          return of(result as T);
        };
      }

}