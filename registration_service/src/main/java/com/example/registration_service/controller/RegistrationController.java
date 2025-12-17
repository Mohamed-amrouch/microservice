package com.example.registration_service.controller;

import com.example.registration_service.dto.EventStatsDTO;
import com.example.registration_service.dto.ParticipantDTO;
import com.example.registration_service.dto.RegistrationDTO;
import com.example.registration_service.modele.Registration;
import com.example.registration_service.service.RegistrationService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class RegistrationController {

    private final RegistrationService service;

    // REGISTER
    @PostMapping
    public Registration register(
            @RequestParam Long eventId,
            @RequestParam Long userId
    ) {
        return service.register(eventId, userId);
    }

    // UNREGISTER
    @DeleteMapping
    public void unregister(
            @RequestParam Long eventId,
            @RequestParam Long userId
    ) {
        service.unregister(eventId, userId);
    }

    // CHECK
    @GetMapping("/check")
    public boolean isRegistered(
            @RequestParam Long eventId,
            @RequestParam Long userId
    ) {
        return service.isRegistered(eventId, userId);
    }

    
    @GetMapping("/user/{userId}")
    public List<RegistrationDTO> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }
   
    
    @GetMapping("/event/{eventId}/participants")
    public List<ParticipantDTO> getParticipants(@PathVariable Long eventId) {
        return service.getParticipantsWithDetails(eventId);
    }
    
    
    @GetMapping("/stats/{eventId}")
    public EventStatsDTO getStats(@PathVariable Long eventId) {
        return service.getStatsByEvent(eventId);
    }

    @GetMapping("/event/{eventId}")
    public List<Registration> getByEvent(@PathVariable Long eventId) {
        return service.getByEvent(eventId);
    }


}
