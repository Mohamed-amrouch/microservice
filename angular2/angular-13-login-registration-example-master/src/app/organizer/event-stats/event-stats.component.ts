import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { EventService } from '../../_services/event.service';

@Component({
  selector: 'app-event-stats',
  templateUrl: './event-stats.component.html',
  styleUrls: ['./event-stats.component.css']
})
export class EventStatsComponent implements OnInit {

  eventId!: number;
  stats: any = null;

  constructor(
    private route: ActivatedRoute,
    private eventService: EventService
  ) {}

  ngOnInit(): void {
    this.eventId = Number(this.route.snapshot.paramMap.get('id'));
    console.log('EVENT ID:', this.eventId);

    this.eventService.getStats(this.eventId).subscribe({
      next: (data) => {
        console.log('STATS:', data);
        this.stats = data;
      },
      error: (err) => {
        console.error('ERROR:', err);
      }
    });
  }
}
