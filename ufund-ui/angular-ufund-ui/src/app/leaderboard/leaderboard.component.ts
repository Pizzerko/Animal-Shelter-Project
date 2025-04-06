import { Component } from '@angular/core';
import { UserLogin } from '../userlogin.model';
import { LeaderboardService  } from '../leaderboard.service';

@Component({
  selector: 'app-leaderboard',
  standalone: false,
  templateUrl: './leaderboard.component.html',
  styleUrl: './leaderboard.component.css'
})
export class LeaderboardComponent {
  users: UserLogin[] = [];

  constructor(private leaderboardService: LeaderboardService) { }

  ngOnInit() {
    this.getTopContributors();
  }

  getTopContributors(): void {
    this.leaderboardService.getTopContributors()
    .subscribe(users => {
      this.users = users
    });
  }
}
