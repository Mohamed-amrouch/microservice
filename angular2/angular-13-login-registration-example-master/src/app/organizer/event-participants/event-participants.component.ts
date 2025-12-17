import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { RegistrationService } from '../../_services/registration.service';

@Component({
  selector: 'app-event-participants',
  templateUrl: './event-participants.component.html',
  styleUrls: ['./event-participants.component.css']
})
export class EventParticipantsComponent implements OnInit {

  participants: any[] = [];
  eventId!: number;

  constructor(
    private route: ActivatedRoute,
    private registrationService: RegistrationService
  ) {}

  ngOnInit(): void {
    this.eventId = +this.route.snapshot.params['id'];
    this.loadParticipants();
  }

  loadParticipants() {
    this.registrationService.getParticipantsByEvent(this.eventId)
      .subscribe({
        next: data => this.participants = data,
        error: err => console.error(err)
      });
  }
}

