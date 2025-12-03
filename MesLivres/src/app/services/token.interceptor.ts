import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from './auth.service';

const exclude_array: string[] = ['/login', '/register', '/verifyEmail'];

function toExclude(url: string): boolean {
  for (let i = 0; i < exclude_array.length; i++) {
    if (url.search(exclude_array[i]) !== -1) {
      return true;
    }
  }
  return false;
}

export const tokenInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  if (!toExclude(req.url)) {
    const jwt = authService.getToken();
    if (jwt) {
      const reqWithToken = req.clone({
        setHeaders: { Authorization: `Bearer ${jwt}` }
      });
      return next(reqWithToken);
    }
  }
  return next(req);
};
