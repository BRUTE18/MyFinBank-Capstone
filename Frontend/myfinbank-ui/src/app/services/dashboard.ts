import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Auth } from './auth';

export interface DashboardStats {
  totalLoans: number;
  pendingLoans: number;
  underReviewLoans: number;
  approvedLoans: number;
  rejectedLoans: number;
  abeyanceLoans: number;
}

@Injectable({
  providedIn: 'root',
})
export class Dashboard {
  private baseUrl = 'http://localhost:8080/api/dashboard';

  constructor(private http: HttpClient, private authService: Auth) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();

    return new HttpHeaders({
      Authorization: `Bearer ${token}`,
      'Content-Type': 'application/json',
    });
  }

  getStats(): Observable<DashboardStats> {
    return this.http.get<DashboardStats>(
      `${this.baseUrl}/stats`,
      { headers: this.getHeaders() }
    );
  }
}