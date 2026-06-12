import { Routes } from '@angular/router';

import { Login } from './pages/login/login';
import { Register } from './pages/register/register';
import { CustomerDashboard } from './pages/customer-dashboard/customer-dashboard';
import { OfficerDashboard } from './pages/officer-dashboard/officer-dashboard';
import { ManagerDashboard } from './pages/manager-dashboard/manager-dashboard';
import { ApplyLoan } from './pages/apply-loan/apply-loan';
import { MyLoans } from './pages/my-loans/my-loans';
import { ApprovalHistory } from './pages/approval-history/approval-history';

import { authGuard } from './guards/auth-guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },

  { path: 'login', component: Login },
  { path: 'register', component: Register },

  { path: 'customer-dashboard', component: CustomerDashboard, canActivate: [authGuard] },
  { path: 'officer-dashboard', component: OfficerDashboard, canActivate: [authGuard] },
  { path: 'manager-dashboard', component: ManagerDashboard, canActivate: [authGuard] },

  { path: 'apply-loan', component: ApplyLoan, canActivate: [authGuard] },
  { path: 'my-loans', component: MyLoans, canActivate: [authGuard] },
  { path: 'approval-history/:loanId', component: ApprovalHistory, canActivate: [authGuard] },

  { path: '**', redirectTo: 'login' }
];