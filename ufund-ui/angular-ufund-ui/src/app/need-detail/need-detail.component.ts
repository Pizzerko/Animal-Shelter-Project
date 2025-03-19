import { Component, Input } from '@angular/core';
import { Need } from '../need';
import { ActivatedRoute } from '@angular/router';
import { Location } from '@angular/common';
import { NeedService } from '../need.service';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-need-detail',
  standalone: false,
  templateUrl: './need-detail.component.html',
  styleUrls: ['./need-detail.component.css']
})
export class NeedDetailComponent {
  @Input() need?: Need;

  constructor(private route: ActivatedRoute, private needService: NeedService, private location: Location, private authService: AuthService) { }

  ngOnInit(): void {
    this.getNeed();
  }

  getNeed(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.needService.getNeed(id)
      .subscribe(need => this.need = need);
  }

  goBack(): void {
    this.location.back();
  }

  save(): void {
    if (this.need) {
      this.needService.updateNeed(this.need)
        .subscribe(() => this.goBack());
    }
  }

  isAdmin(): boolean {
    return this.authService.getRole() === 'admin';
  }
}
