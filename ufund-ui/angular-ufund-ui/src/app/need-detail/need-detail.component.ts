import { Component, Input } from '@angular/core';
import { Need } from '../need';

@Component({
  selector: 'app-need-detail',
  standalone: false,
  templateUrl: './need-detail.component.html',
  styleUrl: './need-detail.component.css'
})
export class NeedDetailComponent {
  @Input() need?: Need;
}
