import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

import { Loan, LoanApplicationResponse } from '../../services/loan';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-my-loans',
  imports: [CommonModule],
  templateUrl: './my-loans.html',
  styleUrl: './my-loans.css',
})
export class MyLoans implements OnInit {
  loans: LoanApplicationResponse[] = [];
  errorMessage = '';

  constructor(
    private loanService: Loan,
    private authService: Auth,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadMyLoans();
  }

  loadMyLoans(): void {
    this.loanService.getMyLoans().subscribe({
      next: (response) => {
        this.loans = response;
        this.errorMessage = '';
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.log(error);
        this.errorMessage = 'Unable to load loans';
        this.cdr.detectChanges();
      },
    });
  }

  viewHistory(loanId: number): void {
    this.router.navigate(['/approval-history', loanId]);
  }

  backToDashboard(): void {
    this.router.navigate(['/customer-dashboard']);
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  getStatusClass(status: string): string {
    if (status === 'APPROVED') {
      return 'bg-success';
    }

    if (status === 'REJECTED') {
      return 'bg-danger';
    }

    if (status === 'UNDER_REVIEW') {
      return 'bg-info text-dark';
    }

    if (status === 'ABEYANCE') {
      return 'bg-secondary';
    }

    return 'bg-warning text-dark';
  }
}