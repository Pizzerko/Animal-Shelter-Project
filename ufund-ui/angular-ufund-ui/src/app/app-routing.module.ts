import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { NeedsComponent } from './needs/needs.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { NeedDetailComponent } from './need-detail/need-detail.component';
import { QnAComponent } from './qn-a/qn-a.component';
import { LoginComponent } from './login/login.component';
import { AuthGuard } from './auth.guard';
import { AdminGuard } from './admin.guard';
import { LoginGuard } from './login.guard';
import { HelperGuard } from './helper.guard';
import { BasketComponent } from './basket/basket.component';
import { CheckoutComponent } from './checkout/checkout.component';
import { LeaderboardComponent } from './leaderboard/leaderboard.component';

const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: 'admin/cupboard', component: NeedsComponent , canActivate: [AdminGuard] },
  { path: 'helper/dashboard', component: DashboardComponent , canActivate: [HelperGuard] },
  { path: 'admin/dashboard', component: DashboardComponent , canActivate: [AdminGuard] },
  { path: 'admin/detail/:id', component: NeedDetailComponent , canActivate: [AdminGuard] },
  { path: 'helper/detail/:id', component: NeedDetailComponent , canActivate: [HelperGuard] },
  { path: 'admin/leaderboard', component: LeaderboardComponent, canActivate: [AdminGuard]},
  { path: 'helper/leaderboard', component: LeaderboardComponent, canActivate: [HelperGuard]},
  { path: 'detail/:id', component: NeedDetailComponent },
  { path: 'login', component: LoginComponent , canActivate: [LoginGuard] },
  { path: 'basket', component: BasketComponent, canActivate: [HelperGuard] },
  { path: 'checkout', component: CheckoutComponent, canActivate: [HelperGuard] },
  { path: 'helper/qna', component: QnAComponent , canActivate: [HelperGuard] },
  { path: 'admin/qna', component: QnAComponent , canActivate: [AdminGuard] },
  { path: 'logout', redirectTo: '/login' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
