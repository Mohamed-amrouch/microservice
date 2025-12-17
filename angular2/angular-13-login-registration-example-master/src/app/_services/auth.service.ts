import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../modeles/user';
const AUTH_API = 'http://localhost:8081/';

const httpOptions = {
  headers: new HttpHeaders({ 'Content-Type': 'application/json' })
};

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  constructor(private http: HttpClient) { }

  login(name: string, password: string): Observable<any> {
    return this.http.post(AUTH_API + 'users/login', {
      name,
      password
    }, httpOptions);
  }

  create(userr:User): Observable<any> {
    return this.http.post(AUTH_API + 'users', userr,
       httpOptions);
  }
}
