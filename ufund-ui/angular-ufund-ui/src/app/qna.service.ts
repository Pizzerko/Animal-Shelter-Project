import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { tap, catchError } from 'rxjs/operators';
import { MessageService } from './message.service';
import { Question } from './question';

@Injectable({
  providedIn: 'root'
})
export class QnAService {
  private qnaUrl = 'http://localhost:8080/questions';

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
  };

  constructor(private http: HttpClient, private messageService: MessageService) {}

  /** GET all questions */
  getQuestions(): Observable<Question[]> {
    return this.http.get<Question[]>(this.qnaUrl).pipe(
      tap(_ => this.log('fetched questions')),
      catchError(this.handleError<Question[]>('getQuestions', []))
    );
  }

  /** POST: add a new question */
  addQuestion(question: Question): Observable<Question> {
    return this.http.post<Question>(this.qnaUrl, question, this.httpOptions).pipe(
      tap((newQuestion: Question) => this.log(`added question with id=${newQuestion.id}`)),
      catchError(this.handleError<Question>('addQuestion'))
    );
  }

  /** DELETE: delete the question */
  deleteQuestion(id: number): Observable<any> {
    const url = `${this.qnaUrl}/${id}`;
    return this.http.delete(url, this.httpOptions).pipe(
      tap(_ => this.log(`deleted question id=${id}`)),
      catchError(this.handleError<any>('deleteQuestion'))
    );
  }

  /** PUT: update the answer for a question */
  updateAnswer(id: number, answer: string): Observable<any> {
    const url = `${this.qnaUrl}/${id}`;
    return this.http.put(url, answer, { ...this.httpOptions, responseType: 'text' }).pipe(
      tap(_ => this.log(`updated answer for question id=${id}`)),
      catchError(this.handleError<any>('updateAnswer'))
    );
  }

  /** DELETE: delete the answer for a question */
  deleteAnswer(id: number): Observable<any> {
    const url = `${this.qnaUrl}/${id}/answer`;
    return this.http.delete(url, this.httpOptions).pipe(
      tap(_ => this.log(`deleted answer for question id=${id}`)),
      catchError(this.handleError<any>('deleteAnswer'))
    );
  }

  /** Log a QnAService message with the MessageService */
  private log(message: string) {
    this.messageService.add(`QnAService: ${message}`);
  }

  /** Handle HTTP operation that failed */
  private handleError<T>(operation = 'operation', result?: T) {
    return (error: any): Observable<T> => {
      console.error(error); // log to console instead
      this.log(`${operation} failed: ${error.message}`);
      return of(result as T);
    };
  }
}