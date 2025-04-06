import { Injectable } from '@angular/core';
import { UserLogin } from './userlogin.model';
import { Observable, of } from 'rxjs';
import { MessageService } from './message.service';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { catchError, map, tap } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class LeaderboardService {

  constructor(private messageService: MessageService, private http: HttpClient) { }

  private leaderboardUrl = 'http://localhost:8080/leaderboard';

  getTopContributors(): Observable<UserLogin[]> {
    console.log('getTopContributors called');
    const url = `${this.leaderboardUrl}`;
    return this.http.get<UserLogin[]>(this.leaderboardUrl)
    .pipe(
      tap(_ => this.log(`fetched top contributors`))
    );
  }

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
  };

  /** Log a LeaderboardService message with the MessageService */
  private log(message: string) {
    this.messageService.add(`LeaderboardService: ${message}`);
  }

}
