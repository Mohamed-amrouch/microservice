import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Event } from '../modeles/event';

@Injectable({
  providedIn: 'root'
})
export class EventService {

  private API_URL = 'http://localhost:8082/events';

  constructor(private http: HttpClient) {}

  getAllEvents(): Observable<Event[]> {
    return this.http.get<Event[]>(this.API_URL);
  }

  getEvent(id: number): Observable<Event> {
    return this.http.get<Event>(`${this.API_URL}/${id}`);
  }

  updateEvent(event: Event): Observable<Event> {
    return this.http.put<Event>(`${this.API_URL}/${event.id}`, event);
  }

  /////
    getByOrganizer(organizer: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.API_URL}/organizer/${organizer}`);
  }
  createEvent(event: any) {
    
  return this.http.post(`${this.API_URL}/create`, event);
}

  delete(eventId: number): Observable<any> {
    return this.http.delete(`${this.API_URL}/${eventId}`);
  }
  /////

  getStats(eventId: number) {
  return this.http.get<any>(`${this.API_URL}/${eventId}/stats`);
}

searchEvents(params: any) {
  return this.http.get<any[]>(`${this.API_URL}/search`, { params });
}

cancelEvent(eventId: number): Observable<void> {
  return this.http.delete<void>(`${this.API_URL}/events/${eventId}`);
}


}
export { Event };

