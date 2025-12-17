package com.example.registration_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.registration_service.dto.Event;



@FeignClient(name = "event-service", url = "http://localhost:8082")
	public interface eventservice {
	    @GetMapping("/events/{id}")
	    Event getEventById(@PathVariable("id") Long id);
}
