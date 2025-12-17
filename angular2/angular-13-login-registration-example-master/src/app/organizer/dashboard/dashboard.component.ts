import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { EventService } from '../../_services/event.service';
import { TokenStorageService } from '../../_services/token-storage.service';

@Component({
  selector: 'app-organizer-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class OrganizerDashboardComponent implements OnInit {

  events: any[] = [];
  organizer!: string;

  constructor(
    private eventService: EventService,
    private tokenStorage: TokenStorageService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const user = this.tokenStorage.getUser();
    if (!user) {
      this.router.navigate(['/login']);
      return;
    }

    this.organizer = user.name;
    this.loadEvents();
  }

  loadEvents() {
    this.eventService.getByOrganizer(this.organizer).subscribe({
      next: data => this.events = data,
      error: err => console.error(err)
    });
  }

  createEvent() {
    this.router.navigate(['/organizer/event-create']);
  }

  editEvent(eventId: number) {
    this.router.navigate(['/organizer/event-edit', eventId]);
  }

  participants(eventId: number) {
  this.router.navigate(['/organizer/event-participants', eventId]);
}

  stats(eventId: number) {
    this.router.navigate(['/organizer/event-stats', eventId]);
  }

  cancelEvent(eventId: number) {
  if (confirm("Voulez-vous vraiment annuler cet événement ?")) {
    this.eventService.cancelEvent(eventId).subscribe({
      next: () => {
        alert("Événement annulé !");
        this.loadEvents(); // recharge la liste
      },
      error: err => console.error(err)
    });
  }
}



  
}
