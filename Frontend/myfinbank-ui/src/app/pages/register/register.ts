import { Component } from '@angular/core';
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

  successMessage = '';
  errorMessage = '';

  constructor(private authService: Auth, private router: Router) {}

  register(): void {
    const request = {
      name: this.name,
      email: this.email,
      password: this.password,
      role: this.role,
    };

    this.authService.register(request).subscribe({
      next: (response) => {
        this.successMessage = response.message;
        this.errorMessage = '';

        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 1000);
      },
      error: () => {
        this.errorMessage = 'Registration failed';
        this.successMessage = '';
      },
    });
  }
}