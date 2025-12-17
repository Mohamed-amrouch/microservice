
import { Component, OnInit } from '@angular/core';
import { RegistrationService } from '../../_services/registration.service';
import { TokenStorageService } from 'src/app/_services/token-storage.service';

@Component({
  selector: 'app-my-event',
  templateUrl: './my-events.component.html',
})
export class MyEventComponent implements OnInit {

  registrations: any[] = [];
  userId: any;
  

  constructor(private regService: RegistrationService ,
    private tokenStorage: TokenStorageService
  ) {}

  ngOnInit(): void {
    this.userId = this.tokenStorage.getUser()?.id;
    this.loadRegistrations();
    
  }

  loadRegistrations() {
    // Récupérer toutes les inscriptions de l'utilisateur
    this.regService.getByUser(this.userId).subscribe(data => {
      console.log(data);  
      this.registrations = data;
    });
  }

  unregister(eventId: number) {
  this.regService.unregister(eventId, this.userId).subscribe({
    next: () => this.loadRegistrations(),  // recharge la liste
    error: (err) => alert(err.error?.message || 'Error unregistering')
  });
}

reactivate(eventId: number) {
  this.regService.register(eventId, this.userId).subscribe({
    next: () => this.loadRegistrations(), // recharge la liste
    error: (err) => alert(err.error?.message || 'Error reactivating registration')
  });
}
}
