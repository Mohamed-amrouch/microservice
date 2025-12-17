package com.example.event_service.controller;
import com.example.event_service.dto.EventStatsDTO;
import com.example.event_service.model.Event;       
import com.example.event_service.service.EventService;
import com.example.event_service.service.FileStorageService;

import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/events")
@CrossOrigin(origins = "http://localhost:4200",
allowedHeaders = "*",
methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class EventController {
	@Autowired
    private  EventService eventService;
	@Autowired
	private FileStorageService fileStorageService;
  
   /* @PostMapping
    public Event create(@RequestBody Event event) {
        return eventService.save(event);
    }   */
	
	
	@PostMapping( value = "/create",consumes = "multipart/form-data")
	public Event createEvent(
	        @RequestPart("event") Event event,
	        @RequestPart(value = "files", required = false) MultipartFile[] files
	) {
	    return eventService.save(event);
	}

    @GetMapping
    public List<Event> getAll() {
        return eventService.findAll();
    }

    @GetMapping("/{id}")
    public Event getOne(@PathVariable Long id) {
        return eventService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        eventService.delete(id);
    }
    
    @PutMapping("/{id}")
    public Event update(@PathVariable Long id,@RequestBody Event e) {
        return eventService.updateEvent(e);
    }
    
    @GetMapping("/organizer/{organizer}")
    public List<Event> getByOrganizer(@PathVariable String organizer) {
        return eventService.getByOrganizer(organizer);
    }
    
    @GetMapping("/{id}/stats")
    public EventStatsDTO stats(@PathVariable Long id) {
        return eventService.getStats(id);
    }
    
    @GetMapping("/search")
    public List<Event> searchEvents(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String location,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endDate
    ) {
        return eventService.search(keyword, location, startDate, endDate);
    }



}
