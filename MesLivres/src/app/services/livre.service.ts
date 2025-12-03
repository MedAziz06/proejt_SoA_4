import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Livre } from '../model/livre.model';
import { Auteur } from '../model/auteur.model';

@Injectable({
  providedIn: 'root'
})
export class LivreService {

  apiURL: string = 'http://localhost:8090/livres';
  // auteurs
  apiURLAut: string = 'http://localhost:8090/auteurs';

  constructor(private http: HttpClient) { }

  listeLivres(): Observable<Livre[]> {
    return this.http.get<Livre[]>(`${this.apiURL}/all`);
  }

  ajouterLivre(livre: Livre): Observable<Livre> {
    return this.http.post<Livre>(`${this.apiURL}/addlivre`, livre);
  }

  supprimerLivre(id: number) {
    return this.http.delete(`${this.apiURL}/dellivre/${id}`);
  }

  consulterLivre(id: number): Observable<Livre> {
    return this.http.get<Livre>(`${this.apiURL}/getbyid/${id}`);
  }

  updateLivre(livre: Livre): Observable<Livre> {
    return this.http.put<Livre>(`${this.apiURL}/updatelivre`, livre);
  }

  listeAuteurs(): Observable<Auteur[]> {
    return this.http.get<Auteur[]>(`${this.apiURLAut}/all`);
  }

  rechercherParAuteur(idAut: number): Observable<Livre[]> {
    return this.http.get<Livre[]>(`${this.apiURL}/livresaut/${idAut}`);
  }

  rechercherParNom(nom: string): Observable<Livre[]> {
    return this.http.get<Livre[]>(`${this.apiURL}/livresByName/${nom}`);
  }

  ajouterAuteur(auteur: Auteur) {
    return this.http.post<Auteur>(this.apiURLAut, auteur);
  }

  updateAuteur(auteur: Auteur) {
    return this.http.put<Auteur>(this.apiURLAut + '/' + auteur.idAuteur, auteur);
  }

  supprimerAuteur(idAuteur: number) {
    return this.http.delete(this.apiURLAut + '/' + idAuteur);
  }
}
