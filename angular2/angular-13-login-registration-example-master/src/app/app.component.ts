import { Component, OnInit } from '@angular/core';
import { TokenStorageService } from './_services/token-storage.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {

  isLoggedIn = false;
  role = '';
  username = '';

  constructor(private tokenStorageService: TokenStorageService) {}

  ngOnInit(): void {
    const user = this.tokenStorageService.getUser();

    if (user) {
      this.isLoggedIn = true;
      this.role = user.role;      // participant | organizer
      this.username = user.name;  // 
    }
  }

  logout(): void {
    this.tokenStorageService.signOut();
    window.location.href = '/login';
  }
}
