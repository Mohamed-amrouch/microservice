package com.example.event_service.clients;

import com.example.event_service.dto.EventStatsDTO;
import com.example.event_service.dto.RegistrationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "registration-service", url = "http://localhost:8083")
public interface RegistrationClient {
    @GetMapping("/registrations/event/{eventId}")
    List<RegistrationResponse> getRegistrationsByEvent(@PathVariable Long eventId);
    @GetMapping("/registrations/stats/{eventId}")
    EventStatsDTO getEventStats(@PathVariable Long eventId);
}
