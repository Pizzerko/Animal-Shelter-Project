import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { NeedsComponent } from './needs/needs.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { NeedDetailComponent } from './need-detail/need-detail.component';
import { LoginComponent } from './login/login.component';
import { AuthGuard } from './auth.guard';
import { AdminGuard } from './admin.guard';
import { LoginGuard } from './login.guard';
import { HelperGuard } from './helper.guard';

const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: 'admin/cupboard', component: NeedsComponent , canActivate: [AdminGuard] },
  { path: 'helper/dashboard', component: DashboardComponent , canActivate: [HelperGuard] },
  { path: 'admin/dashboard', component: DashboardComponent , canActivate: [AdminGuard] },
  { path: 'admin/detail/:id', component: NeedDetailComponent , canActivate: [AdminGuard] },
  { path: 'helper/detail/:id', component: NeedDetailComponent , canActivate: [HelperGuard] },
  { path: 'detail/:id', component: NeedDetailComponent },
  { path: 'login', component: LoginComponent , canActivate: [LoginGuard] },
  { path: 'logout', redirectTo: '/login' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
