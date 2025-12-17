import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { RegisterComponent } from './register/register.component';
import { LoginComponent } from './login/login.component';
import { HomeComponent } from './home/home.component';

import { EventCreateComponent } from './organizer/event-create/event-create.component';
import { EventEditComponent } from './organizer/event-edit/event-edit.component';
import { EventDetailComponent } from './participant/event-details/event-details.component';
import { MyEventComponent } from './participant/my-events/my-events.component';
import { OrganizerDashboardComponent } from './organizer/dashboard/dashboard.component';
import { EventParticipantsComponent } from './organizer/event-participants/event-participants.component';
import { EventStatsComponent } from './organizer/event-stats/event-stats.component';


const routes: Routes = [
  { path: 'home', component: HomeComponent },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  
  
  { path: 'organizer/event-edit/:id', component: EventEditComponent },
  {path: 'organizer/event-create', component: EventCreateComponent },
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'participant/event-details/:id', component: EventDetailComponent },
   { path: 'participant/my-events', component: MyEventComponent },
   { path: 'organizer', component: OrganizerDashboardComponent },
  { path: '', redirectTo: '/organizer', pathMatch: 'full' },
   { path: 'organizer/event-participants/:id', component: EventParticipantsComponent },
   { path: 'organizer/event-stats/:id', component: EventStatsComponent }

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
