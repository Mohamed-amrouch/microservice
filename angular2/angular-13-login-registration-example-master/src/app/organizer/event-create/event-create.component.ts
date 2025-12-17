import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { EventService } from '../../_services/event.service';
import { TokenStorageService } from '../../_services/token-storage.service';

@Component({
  selector: 'app-event-create',
  templateUrl: './event-create.component.html',
  styleUrls: ['./event-create.component.css']
})
export class EventCreateComponent {

  event: any = {
    title: '',
    description: '',
    location: '',
    startDate: '',
    endDate: '',
    organizer: ''
  };

  selectedFiles: File[] = [];

  constructor(
    private eventService: EventService,
    private tokenStorage: TokenStorageService,
    private router: Router
  ) {}

  ngOnInit() {
    const user = this.tokenStorage.getUser();
    this.event.organizer = user.name;
  }

  // 📂 FILE INPUT
  onFileSelected(event: any) {
    this.selectedFiles = Array.from(event.target.files);
  }

  // 🚀 SUBMIT
  onSubmit() {
    const formData = new FormData();

    // JSON EVENT
    formData.append(
      'event',
      new Blob([JSON.stringify(this.event)], { type: 'application/json' })
    );

    // FILES
    this.selectedFiles.forEach(file => {
      formData.append('files', file);
    });

    this.eventService.createEvent(formData).subscribe({
      next: () => {
        alert('Event created successfully');
        this.router.navigate(['/organizer']);
      },
      error: err => console.error(err)
    });
  }
}
