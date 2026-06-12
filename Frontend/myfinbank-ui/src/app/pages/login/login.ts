import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-login',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  email = '';
  password = '';
  errorMessage = '';

  constructor(private authService: Auth, private router: Router) {}

  login(): void {
    const request = {
      email: this.email,
      password: this.password,
    };

    this.authService.login(request).subscribe({
      next: (response) => {
        this.authService.saveUser(response);

        if (response.role === 'CUSTOMER') {
          this.router.navigate(['/customer-dashboard']);
          return;
        }

        if (response.role === 'LOAN_OFFICER') {
          this.router.navigate(['/officer-dashboard']);
          return;
        }

        if (response.role === 'MANAGER') {
          this.router.navigate(['/manager-dashboard']);
          return;
        }

        this.errorMessage = 'Invalid role';
      },
      error: (error) => {
        console.log(error);
        this.errorMessage = 'Invalid email or password';
      },
    });
  }
}