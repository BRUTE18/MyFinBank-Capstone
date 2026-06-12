import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-customer-dashboard',
  imports: [CommonModule],
  templateUrl: './customer-dashboard.html',
  styleUrl: './customer-dashboard.css',
})
export class CustomerDashboard {
  name = '';

  constructor(private authService: Auth, private router: Router) {
    this.name = this.authService.getName() || 'Customer';
  }

  goToApplyLoan(): void {
    this.router.navigate(['/apply-loan']);
  }

  goToMyLoans(): void {
    this.router.navigate(['/my-loans']);
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}