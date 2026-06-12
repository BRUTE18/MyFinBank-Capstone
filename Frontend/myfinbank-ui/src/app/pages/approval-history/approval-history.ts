import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';

import { Approval, ApprovalHistoryResponse } from '../../services/approval';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-approval-history',
  imports: [CommonModule],
  templateUrl: './approval-history.html',
  styleUrl: './approval-history.css',
})
export class ApprovalHistory implements OnInit {
  loanId = 0;
  historyList: ApprovalHistoryResponse[] = [];
  errorMessage = '';

  constructor(
    private approvalService: Approval,
    private authService: Auth,
    private route: ActivatedRoute,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loanId = Number(this.route.snapshot.paramMap.get('loanId'));
    this.loadHistory();
  }

  loadHistory(): void {
    this.approvalService.getHistoryByLoanId(this.loanId).subscribe({
      next: (response) => {
        this.historyList = response;
        this.errorMessage = '';
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.log(error);
        this.errorMessage = 'Unable to load approval history';
        this.cdr.detectChanges();
      },
    });
  }

  goBack(): void {
    window.history.back();
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  getActionClass(action: string): string {
    if (action === 'APPROVED') return 'bg-success';
    if (action === 'REJECTED') return 'bg-danger';
    if (action === 'UNDER_REVIEW') return 'bg-info text-dark';
    if (action === 'ABEYANCE') return 'bg-secondary';
    return 'bg-warning text-dark';
  }
}