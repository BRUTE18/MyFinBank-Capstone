import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

import { Loan, LoanApplicationResponse } from '../../services/loan';
import { Approval } from '../../services/approval';
import { Auth } from '../../services/auth';
import { Dashboard, DashboardStats } from '../../services/dashboard';

@Component({
  selector: 'app-officer-dashboard',
  imports: [CommonModule],
  templateUrl: './officer-dashboard.html',
  styleUrl: './officer-dashboard.css',
})
export class OfficerDashboard implements OnInit {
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

  officerId = 2;

  constructor(
    private loanService: Loan,
    private approvalService: Approval,
    private authService: Auth,
    private dashboardService: Dashboard,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {
    this.name = this.authService.getName() || 'Loan Officer';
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

  markUnderReview(loanId: number): void {
    const request = {
      loanId: loanId,
      action: 'UNDER_REVIEW',
      remarks: 'Application reviewed and forwarded to manager',
      performedBy: this.officerId,
    };

    this.approvalService.updateLoanStatus(request).subscribe({
      next: () => {
        this.successMessage = 'Loan marked as UNDER_REVIEW';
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