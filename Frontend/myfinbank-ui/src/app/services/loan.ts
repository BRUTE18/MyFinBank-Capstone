import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Auth } from './auth';

export interface LoanApplicationRequest {
  vehicleName: string;
  vehiclePrice: number;
  loanAmount: number;
  tenureMonths: number;
  customerId: number;
}

export interface LoanApplicationResponse {
  id: number;
  vehicleName: string;
  vehiclePrice: number;
  loanAmount: number;
  tenureMonths: number;
  interestRate: number;
  emi: number;
  status: string;
  customerName: string;
  appliedAt: string;
}

@Injectable({
  providedIn: 'root',
})
export class Loan {
  private baseUrl = 'http://localhost:8080/api/loans';

  constructor(private http: HttpClient, private authService: Auth) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();

    return new HttpHeaders({
      Authorization: `Bearer ${token}`,
    });
  }

  applyLoan(request: LoanApplicationRequest): Observable<LoanApplicationResponse> {
    return this.http.post<LoanApplicationResponse>(
      `${this.baseUrl}/apply`,
      request,
      { headers: this.getHeaders() }
    );
  }

  getMyLoans(): Observable<LoanApplicationResponse[]> {
    return this.http.get<LoanApplicationResponse[]>(
      `${this.baseUrl}/my-loans`,
      { headers: this.getHeaders() }
    );
  }

  getAllLoans(): Observable<LoanApplicationResponse[]> {
    return this.http.get<LoanApplicationResponse[]>(
      this.baseUrl,
      { headers: this.getHeaders() }
    );
  }
  
}