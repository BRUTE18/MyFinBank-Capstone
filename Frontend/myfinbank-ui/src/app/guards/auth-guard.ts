import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { Auth } from '../services/auth';

export const authGuard: CanActivateFn = (route) => {
  const authService = inject(Auth);
  const router = inject(Router);

  if (!authService.isLoggedIn()) {
    router.navigate(['/login']);
    return false;
  }

  const role = authService.getRole();
  const path = route.routeConfig?.path;

  if (path === 'customer-dashboard' && role !== 'CUSTOMER') {
    redirectByRole(role, router);
    return false;
  }

  if (path === 'apply-loan' && role !== 'CUSTOMER') {
    redirectByRole(role, router);
    return false;
  }

  if (path === 'my-loans' && role !== 'CUSTOMER') {
    redirectByRole(role, router);
    return false;
  }

  if (path === 'officer-dashboard' && role !== 'LOAN_OFFICER') {
    redirectByRole(role, router);
    return false;
  }

  if (path === 'manager-dashboard' && role !== 'MANAGER') {
    redirectByRole(role, router);
    return false;
  }

  return true;
};

function redirectByRole(role: string | null, router: Router): void {
  if (role === 'CUSTOMER') {
    router.navigate(['/customer-dashboard']);
  } else if (role === 'LOAN_OFFICER') {
    router.navigate(['/officer-dashboard']);
  } else if (role === 'MANAGER') {
    router.navigate(['/manager-dashboard']);
  } else {
    router.navigate(['/login']);
  }
}