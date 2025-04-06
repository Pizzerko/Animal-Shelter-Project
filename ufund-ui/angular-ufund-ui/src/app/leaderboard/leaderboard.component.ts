import { Component } from '@angular/core';
import { UserLogin } from '../userlogin.model';
import { LeaderboardService  } from '../leaderboard.service';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-leaderboard',
  standalone: false,
  templateUrl: './leaderboard.component.html',
  styleUrl: './leaderboard.component.css'
})
export class LeaderboardComponent {
  users: UserLogin[] = [];

  constructor(private leaderboardService: LeaderboardService,  private authService: AuthService) { }

  ngOnInit() {
    this.getTopContributors();
  }

  getTopContributors(): void {
    this.leaderboardService.getTopContributors()
    .subscribe(userlogins => 
      this.users = userlogins
    );
  }

  isAdmin(): boolean {
    return this.authService.getRole() === 'admin';
  }
}
