import { Component , OnDestroy } from '@angular/core';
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
  refreshInterval: any;

  constructor(private leaderboardService: LeaderboardService,  private authService: AuthService) { }

  ngOnInit() {
    this.getTopContributors();
    this.refreshInterval = setInterval(() => {
      this.getTopContributors();
    }, 5000);
  }

  ngOnDestroy() {
    // Clears interval to prevent memory leaks
    if (this.refreshInterval) {
      clearInterval(this.refreshInterval);
    }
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
