import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Auth } from './auth';

export interface ApprovalHistoryResponse {
  id: number;
  loanId: number;
  action: string;
  remarks: string;
  performedByName: string;
  performedByRole: string;
  actionDate: string;
}

export interface ApprovalRequest {
  loanId: number;
  action: string;
  remarks: string;
  performedBy: number;
}

@Injectable({
  providedIn: 'root',
})
export class Approval {
  private baseUrl = 'http://localhost:8080/api/approvals';

  constructor(private http: HttpClient, private authService: Auth) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();

    return new HttpHeaders({
      Authorization: `Bearer ${token}`,
      'Content-Type': 'application/json',
    });
  }

  getHistoryByLoanId(loanId: number): Observable<ApprovalHistoryResponse[]> {
    return this.http.get<ApprovalHistoryResponse[]>(
      `${this.baseUrl}/history/${loanId}`,
      { headers: this.getHeaders() }
    );
  }

  updateLoanStatus(request: ApprovalRequest): Observable<any> {
    return this.http.put(`${this.baseUrl}/status`, request, {
      headers: this.getHeaders(),
    });
  }
}