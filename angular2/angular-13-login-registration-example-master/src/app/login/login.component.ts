import { Component, OnInit } from '@angular/core';
import { AuthService } from '../_services/auth.service';
import { TokenStorageService } from '../_services/token-storage.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

  form = {
    name: '',
    password: ''
  };

  isLoggedIn = false;
  isLoginFailed = false;
  errorMessage = '';
  role = '';

  constructor(
    private authService: AuthService,
    private tokenStorage: TokenStorageService
  ) {}

  ngOnInit(): void {
    const user = this.tokenStorage.getUser();
    if (user) {
      this.isLoggedIn = true;
      this.role = user.role;
    }
  }

  onSubmit(): void {
    this.authService.login(this.form.name, this.form.password).subscribe({
      next: user => {
        this.tokenStorage.saveUser(user);

        this.isLoginFailed = false;
        this.isLoggedIn = true;
        this.role = user.role;

        // redirect by role
        if (this.role === 'organizer') {
          window.location.href = '/organizer';
        } else {
          window.location.href = '/home';
        }
      },
      error: err => {
        this.errorMessage = err.error?.message || 'Login failed';
        this.isLoginFailed = true;
      }
    });
  }
}
