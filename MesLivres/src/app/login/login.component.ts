import { Component, OnInit } from '@angular/core';
import { User } from '../model/user.model';
import { AuthService } from '../services/auth.service';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, CommonModule, RouterLink],
  templateUrl: './login.component.html'
})
export class LoginComponent implements OnInit {

  user = new User();
  err: number = 0;
  message: string = 'login ou mot de passe erronés..';

  constructor(private authService: AuthService, private router: Router) { }

  ngOnInit(): void {
  }

  // VERSION MODERNE (recommandée)
  onLoggedin() {
    this.authService.login(this.user).subscribe({
      next: (data) => {
        let jwToken = data.headers.get('Authorization')!;
        this.authService.saveToken(jwToken);
        this.router.navigate(['/']);
      },
      error: (err: any) => {
        this.err = 1;
        if (err.error?.errorCause === 'disabled') {
          this.message = 'Utilisateur désactivé, Veuillez contacter votre Administrateur';
        } else {
          this.message = 'login ou mot de passe erronés..';
        }
      }
    });
  }

  // VERSION ANCIENNE (si la version moderne ne marche pas)
  /*
  onLoggedin() {
    this.authService.login(this.user).subscribe(
      (data) => {
        let jwToken = data.headers.get('Authorization');
        this.authService.saveToken(jwToken);
        this.router.navigate(['/']);
      },
      (erreur) => {
        this.err = 1;
      }
    );
  }
  */
}
