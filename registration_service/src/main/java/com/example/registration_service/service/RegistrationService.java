package com.example.registration_service.service;


import com.example.registration_service.clients.UserClient;
import com.example.registration_service.clients.eventservice;
import com.example.registration_service.dto.Event;
import com.example.registration_service.dto.EventStatsDTO;
import com.example.registration_service.dto.ParticipantDTO;
import com.example.registration_service.dto.RegistrationDTO;
import com.example.registration_service.dto.UserResponse;
import com.example.registration_service.modele.Registration;
import com.example.registration_service.repository.RegistrationRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;


   @Service
   @RequiredArgsConstructor
   public class RegistrationService {

       private final RegistrationRepository repo;
       private final eventservice eventClient;
       private final UserClient userClient ;

       public Registration register(Long eventId, Long userId) {

    	    Registration existing = repo.findByEventIdAndUserId(eventId, userId);

    	    if (existing != null) {
    	        if ("CANCELLED".equals(existing.getStatus())) {
    	            // Réactivation de l'inscription
    	            existing.setStatus("REGISTERED");
    	            Registration updated = repo.save(existing);

    	            

    	            return updated;
    	        } else {
    	            // L'utilisateur est déjà inscrit
    	            throw new RuntimeException("User already registered");
    	        }
    	    }

    	    // Nouvelle inscription
    	    Registration r = Registration.builder()
    	            .eventId(eventId)
    	            .userId(userId)
    	            .status("REGISTERED")
    	            .build();

    	    Registration saved = repo.save(r);

    	   
    	   
    	    return saved;
    	}

   
       // UNREGISTER
       public void unregister(Long eventId, Long userId) {
           Registration r = repo.findByEventIdAndUserId(eventId, userId);
           if (r != null) {
               r.setStatus("CANCELLED");
               repo.save(r);
           }
       }

       // CHECK
       public boolean isRegistered(Long eventId, Long userId) {
           return repo.existsByEventIdAndUserId(eventId, userId);
       }
       
       

       public List<Registration> getByEvent(Long eventId) {
           return repo.findByEventId(eventId);
       }

     /*  public List<Registration> getByUser(Long userId) {
           return repo.findByUserId(userId);
       }
      */ 
       public List<RegistrationDTO> getByUser(Long userId) {
           return repo.findByUserId(userId).stream().map(r -> {
               Event e = eventClient.getEventById(r.getEventId());
               return new RegistrationDTO(
                   e.getId(),
                   e.getTitle(),
                   e.getDescription(),
                   e.getStartDate(),
                   e.getEndDate(),
                   r.getStatus()
               );
           }).collect(Collectors.toList());
       }
       
       
       public List<ParticipantDTO> getParticipantsWithDetails(Long eventId) {

           List<Registration> registrations = repo.findByEventId(eventId);

           return registrations.stream().map(r -> {
               UserResponse user = userClient.getUser(r.getUserId());

               return new ParticipantDTO(
                   r.getUserId(),
                   user.getUsername(),
                   user.getEmail(),
                   r.getStatus()
               );
           }).toList();
       }
       
       
       public EventStatsDTO getStatsByEvent(Long eventId) {

    	    List<Registration> regs = repo.findByEventId(eventId);

    	    long total = regs.size();
    	    long registered = regs.stream().filter(r -> "REGISTERED".equals(r.getStatus())).count();
    	    long confirmed = regs.stream().filter(r -> "CONFIRMED".equals(r.getStatus())).count();
    	    long cancelled = regs.stream().filter(r -> "CANCELLED".equals(r.getStatus())).count();

    	    return new EventStatsDTO(
    	            eventId,
    	            total,
    	            registered,
    	            confirmed,
    	            cancelled
    	    );
    	}

   }
   
   
