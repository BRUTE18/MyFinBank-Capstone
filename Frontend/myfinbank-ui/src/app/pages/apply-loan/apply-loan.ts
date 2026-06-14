import { Component, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import { Loan, LoanApplicationResponse } from '../../services/loan';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-apply-loan',
  imports: [CommonModule, FormsModule],
  templateUrl: './apply-loan.html',
  styleUrl: './apply-loan.css',
})
export class ApplyLoan {
  vehicleName = '';
  vehiclePrice: number | null = null;
  loanAmount: number | null = null;
  tenureMonths: number | null = null;

  successMessage = '';
  errorMessage = '';
  isSubmitting = false;

  loanResult: LoanApplicationResponse | null = null;

  constructor(
    private loanService: Loan,
    private authService: Auth,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  applyLoan(): void {
    if (this.isSubmitting) {
      return;
    }

    if (!this.vehicleName || !this.vehiclePrice || !this.loanAmount || !this.tenureMonths) {
      this.errorMessage = 'Please fill all fields';
      this.successMessage = '';
      return;
    }

    this.isSubmitting = true;
    this.successMessage = '';
    this.errorMessage = '';
    this.loanResult = null;
    this.cdr.detectChanges();

    const request = {
      vehicleName: this.vehicleName,
      vehiclePrice: this.vehiclePrice,
      loanAmount: this.loanAmount,
      tenureMonths: this.tenureMonths,
      customerId: 0,
    };

    this.loanService.applyLoan(request).subscribe({
      next: (response) => {
        this.loanResult = response;
        this.successMessage = 'Loan application submitted successfully';
        this.errorMessage = '';
        this.isSubmitting = false;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.log(error);

        this.errorMessage =
          error.error?.message ||
          error.error?.error ||
          error.error ||
          'Loan application failed. Please try again.';

        this.successMessage = '';
        this.isSubmitting = false;
        this.cdr.detectChanges();
      },
    });
  }

  backToDashboard(): void {
    this.router.navigate(['/customer-dashboard']);
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}