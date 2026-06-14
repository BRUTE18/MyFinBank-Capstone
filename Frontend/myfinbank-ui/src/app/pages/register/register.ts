import { Component, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-register',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register {
  name = '';
  email = '';
  password = '';
  role = 'CUSTOMER';
  annualIncome: number | null = null;

  successMessage = '';
  errorMessage = '';

  isSubmitting = false;
  emailExists = false;

  constructor(
    private authService: Auth,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  checkEmailExists(): void {
    if (!this.email) {
      this.emailExists = false;
      this.errorMessage = '';
      return;
    }

    this.authService.checkEmail(this.email).subscribe({
      next: (exists) => {
        this.emailExists = exists;
        this.errorMessage = exists ? 'Email already registered' : '';
        this.cdr.detectChanges();
      },
      error: () => {
        this.emailExists = false;
        this.cdr.detectChanges();
      },
    });
  }

  register(): void {
    if (this.isSubmitting || this.emailExists) {
      return;
    }

    const request = {
      name: this.name,
      email: this.email,
      password: this.password,
      annualIncome: this.annualIncome,
      role: this.role,
    };

    this.isSubmitting = true;
    this.successMessage = '';
    this.errorMessage = '';
    this.cdr.detectChanges();

    this.authService.register(request).subscribe({
      next: (response) => {
        this.successMessage = response.message || 'Registration successful';
        this.errorMessage = '';
        this.isSubmitting = false;
        this.cdr.detectChanges();

        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 1000);
      },
      error: (error) => {
        console.log(error);

        this.errorMessage =
          error.error?.message ||
          error.error?.error ||
          error.error ||
          'Registration failed. Please try again.';

        this.successMessage = '';
        this.isSubmitting = false;
        this.cdr.detectChanges();
      },
    });
  }
}