import { Component } from '@angular/core';
import { UserLogin } from '../userlogin.model';
import { UserService } from '../user.service';
import {}
//service file to get all users then get all contributions


@Component({
  selector: 'app-leaderboard',
  standalone: false,
  templateUrl: './leaderboard.component.html',
  styleUrl: './leaderboard.component.css'
})
export class LeaderboardComponent {
  users: UserLogin[] = [];
  topContributors: UserLogin[] = [];

  constructor(private userService: UserService) { }

  ngOnInit() {
    this.getTopContributors();
  }

  getTopContributors(): void {
    
  }
}
