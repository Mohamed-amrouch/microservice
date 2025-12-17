import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { TokenStorageService } from '../_services/token-storage.service';
import { EventService } from '../_services/event.service';
import {Event} from '../modeles/event'
@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit {

  events: Event[] = [];

  search = {
    keyword: '',
    location: '',
    date: ''
  };

  constructor(
    private eventService: EventService,
    private tokenStorage: TokenStorageService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadEvents();
  }

  loadEvents(): void {
    this.eventService.getAllEvents().subscribe({
      next: data => this.events = data,
      error: err => console.error(err)
    });
  }

  searchEvents(): void {
    const params: any = {};

    if (this.search.keyword) params.keyword = this.search.keyword;
    if (this.search.location) params.location = this.search.location;
    if (this.search.date)
      params.startDate = this.search.date + 'T00:00:00';

    this.eventService.searchEvents(params)
      .subscribe(data => this.events = data);
  }

  onEventClick(event: Event): void {
    const user = this.tokenStorage.getUser();

    if (!user) {
      this.router.navigate(['/login']);
      return;
    }

    if (user.role === 'organizer') {
      this.router.navigate(['/organizer/event-edit', event.id]);
    } else {
      this.router.navigate(['/participant/event-details', event.id]);
    }
  }
}
