package com.example.event_service.service;

import com.example.event_service.clients.NotificationClient;
import com.example.event_service.clients.RegistrationClient;
import com.example.event_service.dto.EventStatsDTO;
import com.example.event_service.dto.NotificationRequest;
import com.example.event_service.dto.RegistrationResponse;
import com.example.event_service.model.Event;
import com.example.event_service.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private RegistrationClient registrationClient;

    @Autowired
    private NotificationClient notificationClient;

    public Event save(Event e) {
        return eventRepository.save(e);
    }

    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    public Event findById(Long id) {
        return eventRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        eventRepository.deleteById(id);
    }
    
    
    public List<Event> getByOrganizer(String organizer) {
        return eventRepository.findByOrganizer(organizer);
    }

    public Event updateEvent(Event e) {
        Event updated = eventRepository.save(e); 

        // Notify participants
        List<RegistrationResponse> participants = registrationClient.getRegistrationsByEvent(updated.getId());
        for (RegistrationResponse r : participants) {
            NotificationRequest n = new NotificationRequest();
            n.setUserId(r.getUserId());
            n.setTitle("Event Updated");
            n.setBody("Event " + updated.getTitle() + " has been updated.");
            notificationClient.sendNotification(n);
        }

        return updated;
    }
    
    public EventStatsDTO getStats(Long eventId) {
        return registrationClient.getEventStats(eventId);
    }
    
    public List<Event> search(String keyword, String location,
            LocalDateTime startDate, LocalDateTime endDate) {

return eventRepository.search(keyword, location, startDate, endDate);
}


}
