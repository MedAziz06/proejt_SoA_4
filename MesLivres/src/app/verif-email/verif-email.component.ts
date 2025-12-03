import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { User } from '../model/user.model';
import { AuthService } from '../services/auth.service';

@Component({
  selector: 'app-verif-email',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './verif-email.component.html',
  styleUrl: './verif-email.component.css'
})
export class VerifEmailComponent implements OnInit {
  code: string = '';
  user: User = new User();
  err: string = '';

  constructor(
    private route: ActivatedRoute,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.user = this.authService.getRegitredUser();
  }

  onValidateEmail() {
    this.authService.validateEmail(this.code).subscribe({
      next: () => {
        alert('Login successful');
        this.authService.login(this.user).subscribe({
          next: (data) => {
            const jwToken = data.headers.get('Authorization')!;
            this.authService.saveToken(jwToken);
            this.router.navigate(['/']);
          },
          error: (err: any) => {
            console.log(err);
          }
        });
      },
      error: (err: any) => {
        if (err.status === 400 || err.status === 404) {
          const code = err.error?.errorCode;
          if (code === 'INVALID_TOKEN') {
            this.err = 'Code invalide!';
          } else if (code === 'EXPIRED_TOKEN') {
            this.err = 'Code a expiré!';
          } else {
            this.err = err.error?.message ?? 'Erreur lors de la validation du code';
          }
        }
        console.log(err);
      }
    });
  }
}
