import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { RegistrationService } from '../../_services/registration.service';
import { TokenStorageService } from '../../_services/token-storage.service';

@Component({
  selector: 'app-event-detail',
  templateUrl: './event-details.component.html'
})
export class EventDetailComponent implements OnInit {

  eventId!: number;
  user: any;
  isRegistered = false;

  constructor(
    private route: ActivatedRoute,
    private router: Router, // <-- inject Router
    private registrationService: RegistrationService,
    private tokenStorage: TokenStorageService
  ) {}

  ngOnInit(): void {
    this.eventId = Number(this.route.snapshot.paramMap.get('id'));
    this.user = this.tokenStorage.getUser();

    if (this.user) {
      this.checkRegistration();
    }
    
  }

  checkRegistration(): void {
    this.registrationService
      .isRegistered(this.eventId, this.user.id)
      .subscribe(res => {
        this.isRegistered = res;
      });
  }

  register(): void {
    this.registrationService
      .register(this.eventId, this.user.id)
      .subscribe(() => {
        this.isRegistered = true;
        // 🔹 Redirection vers My Events
        this.router.navigate(['/participant/my-events']);
      });
  }

  unregister(): void {
    this.registrationService
      .unregister(this.eventId, this.user.id)
      .subscribe(() => {
        this.isRegistered = false;
      });
  }
}
