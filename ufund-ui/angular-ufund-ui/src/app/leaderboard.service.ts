import { Injectable } from '@angular/core';
import { UserLogin } from './userlogin';
import { Observable, of } from 'rxjs';
import { MessageService } from './message.service';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { catchError, map, tap } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class LeaderboardService {

  constructor() { }

  getTopContributors(): Observable<UserLogin[]> {
    return this.http.get<UserLogin[]>(this.leaderboardURL)
    .pipe(
      tap(_ => this.log('fetched top contributors'))
    );
  }
}
