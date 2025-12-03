import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { User } from '../model/user.model';
import { Observable } from 'rxjs';
import { JwtHelperService } from '@auth0/angular-jwt';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  // URL de l'API users
  apiURL: string = 'http://localhost:8081/users';

  token!: string;

  public loggedUser!: string;
  public isloggedIn: Boolean = false;
  public roles!: string[];

  public regitredUser: User = new User();

  private helper = new JwtHelperService();

  constructor(private router: Router, private http: HttpClient) { }

  // Méthode de login
  login(user: User): Observable<any> {
    return this.http.post<User>(this.apiURL + '/login', user, { observe: 'response' });
  }

  registerUser(user: User) {
    return this.http.post<User>(this.apiURL + '/register', user, { observe: 'response' });
  }

  validateEmail(code: string) {
    return this.http.get<User>(this.apiURL + '/verifyEmail/' + code);
  }

  setRegitredUser(user: User) {
    this.regitredUser = user;
  }

  getRegitredUser() {
    return this.regitredUser;
  }

  // Sauvegarde le token JWT
  saveToken(jwt: string) {
    localStorage.setItem('jwt', jwt);
    this.token = jwt;
    this.isloggedIn = true;
    this.decodeJWT();
  }

  // Charge le token depuis localStorage
  loadToken() {
    this.token = localStorage.getItem('jwt')!;
    this.decodeJWT();
  }

  // Retourne le token
  getToken(): string {
    return this.token;
  }

  // Décode le token JWT
  decodeJWT() {
    if (this.token == undefined)
      return;

    const decodedToken = this.helper.decodeToken(this.token);
    this.roles = decodedToken.roles;
    this.loggedUser = decodedToken.sub;
  }

  // Vérifie si le token est expiré
  isTokenExpired(): Boolean {
    return this.helper.isTokenExpired(this.token);
  }

  // Déconnexion
  logout() {
    this.loggedUser = undefined!;
    this.roles = undefined!;
    this.token = undefined!;
    this.isloggedIn = false;
    localStorage.removeItem('jwt');
    this.router.navigate(['/login']);
  }

  // Vérifie si l'utilisateur est ADMIN
  isAdmin(): Boolean {
    if (!this.roles)
      return false;
    return this.roles.indexOf('ADMIN') >= 0;
  }

  // Méthode appelée au démarrage
  setLoggedUserFromLocalStorage(login: string) {
    this.loggedUser = login;
    this.isloggedIn = true;
    this.loadToken();
  }
}
