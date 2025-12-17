import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

const API_URL = 'http://localhost:8083/registrations';

@Injectable({
  providedIn: 'root'
})
export class RegistrationService {

  constructor(private http: HttpClient) {}

  // REGISTER
  register(eventId: number, userId: number): Observable<any> {
    const params = new HttpParams()
      .set('eventId', eventId)
      .set('userId', userId);

    return this.http.post(API_URL, null, { params });
  }

  // UNREGISTER
  unregister(eventId: number, userId: number): Observable<any> {
    const params = new HttpParams()
      .set('eventId', eventId)
      .set('userId', userId);

    return this.http.delete(API_URL, { params });
  }

  // CHECK REGISTRATION
  isRegistered(eventId: number, userId: number): Observable<boolean> {
    const params = new HttpParams()
      .set('eventId', eventId)
      .set('userId', userId);

    return this.http.get<boolean>(`${API_URL}/check`, { params });
  }

  // GET BY EVENT
  getByEvent(eventId: number): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/event/${eventId}`);
  }

  // GET BY USER
  getByUser(userId: number): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/user/${userId}`);
  }

getParticipantsByEvent(eventId: number): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/event/${eventId}/participants`);
  }


 getUserRegistrations(userId: number): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/user/${userId}`);
  }

  
}