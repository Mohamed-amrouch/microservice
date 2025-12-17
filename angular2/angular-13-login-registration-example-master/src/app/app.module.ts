import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { LoginComponent } from './login/login.component';
import { RegisterComponent } from './register/register.component';
import { HomeComponent } from './home/home.component';
import { CommonModule } from '@angular/common';

import { EventEditComponent } from './organizer/event-edit/event-edit.component';
import { EventDetailComponent } from './participant/event-details/event-details.component';
import { MyEventComponent } from './participant/my-events/my-events.component';
import { OrganizerDashboardComponent } from './organizer/dashboard/dashboard.component';
import { EventCreateComponent } from './organizer/event-create/event-create.component';
import { EventParticipantsComponent } from './organizer/event-participants/event-participants.component';
import { EventStatsComponent } from './organizer/event-stats/event-stats.component';



@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    RegisterComponent,
    HomeComponent,
    
   
    EventEditComponent,
    EventDetailComponent,
    MyEventComponent,
    OrganizerDashboardComponent,
    EventCreateComponent,
    EventParticipantsComponent,
    EventStatsComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    CommonModule,
    ReactiveFormsModule, 
    HttpClientModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
