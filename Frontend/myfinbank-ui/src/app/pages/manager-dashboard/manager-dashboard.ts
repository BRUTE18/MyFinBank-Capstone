import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

import { Loan, LoanApplicationResponse } from '../../services/loan';
import { Approval } from '../../services/approval';
import { Auth } from '../../services/auth';
import { Dashboard, DashboardStats } from '../../services/dashboard';

@Component({
  selector: 'app-manager-dashboard',
  imports: [CommonModule],
  templateUrl: './manager-dashboard.html',
  styleUrl: './manager-dashboard.css',
})
export class ManagerDashboard implements OnInit {
  name = '';
  loans: LoanApplicationResponse[] = [];

  stats: DashboardStats = {
    totalLoans: 0,
    pendingLoans: 0,
    underReviewLoans: 0,
    approvedLoans: 0,
    rejectedLoans: 0,
    abeyanceLoans: 0,
  };

  successMessage = '';
  errorMessage = '';

  managerId = 3;

  constructor(
    private loanService: Loan,
    private approvalService: Approval,
    private authService: Auth,
    private dashboardService: Dashboard,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {
    this.name = this.authService.getName() || 'Manager';
  }

  ngOnInit(): void {
    this.loadStats();
    this.loadAllLoans();
  }

  loadStats(): void {
    this.dashboardService.getStats().subscribe({
      next: (response) => {
        this.stats = response;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.log(error);
      },
    });
  }

  loadAllLoans(): void {
    this.loanService.getAllLoans().subscribe({
      next: (response) => {
        this.loans = response;
        this.errorMessage = '';
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.log(error);
        this.errorMessage = 'Unable to load loan applications';
        this.cdr.detectChanges();
      },
    });
  }

  updateStatus(loanId: number, action: string): void {
    const request = {
      loanId: loanId,
      action: action,
      remarks: `${action} by manager`,
      performedBy: this.managerId,
    };

    this.approvalService.updateLoanStatus(request).subscribe({
      next: () => {
        this.successMessage = `Loan ${action} successfully`;
        this.errorMessage = '';
        this.loadStats();
        this.loadAllLoans();
      },
      error: (error) => {
        console.log(error);
        this.errorMessage = 'Unable to update loan status';
        this.successMessage = '';
        this.cdr.detectChanges();
      },
    });
  }

  viewHistory(loanId: number): void {
    this.router.navigate(['/approval-history', loanId]);
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  getStatusClass(status: string): string {
    if (status === 'APPROVED') return 'bg-success';
    if (status === 'REJECTED') return 'bg-danger';
    if (status === 'UNDER_REVIEW') return 'bg-info text-dark';
    if (status === 'ABEYANCE') return 'bg-secondary';
    return 'bg-warning text-dark';
  }
}