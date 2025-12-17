import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { EventService } from '../../_services/event.service';
import { Event } from '../../_services/event.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { TokenStorageService } from '../../_services/token-storage.service';
@Component({
  selector: 'app-event-edit',
  templateUrl: './event-edit.component.html',
  styleUrls: ['./event-edit.component.css']
})
export class EventEditComponent implements OnInit {
  eventId!: number;
  eventForm!: FormGroup;
  submitted = false;
  errorMessage = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private eventService: EventService,
    private fb: FormBuilder,
     private tokenStorage: TokenStorageService
  ) { }

  ngOnInit(): void {
    this.eventId = Number(this.route.snapshot.paramMap.get('id'));
    this.loadEvent();
    
  }

  loadEvent(): void {
    this.eventService.getEvent(this.eventId).subscribe({
      next: data => {
        this.eventForm = this.fb.group({
          title: [data.title, Validators.required],
          description: [data.description, Validators.required],
          location: [data.location, Validators.required],
          startDate: [data.startDate, Validators.required],
          endDate: [data.endDate, Validators.required]
        });
      },
      error: err => console.error(err)
    });
  }

  onSubmit(): void {
    this.submitted = true;
    if (this.eventForm.invalid) return;
   const user = this.tokenStorage.getUser();
    const updatedEvent: Event = {
      id: this.eventId,
      ...this.eventForm.value,
      organizer: user.name
    };

    this.eventService.updateEvent(updatedEvent).subscribe({
      next: () => {
        alert('Event updated successfully!');
        this.router.navigate(['/home']);
      },
      error: err => this.errorMessage = err.error.message
      
    });  this.router.navigate(['/home']);
  }
}
