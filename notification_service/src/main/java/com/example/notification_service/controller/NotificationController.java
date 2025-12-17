package com.example.notification_service.controller;

import com.example.notification_service.modele.Notification;
import com.example.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
	@Autowired
    private  NotificationService service;

    @PostMapping
    public Notification send(@RequestBody Notification n) {
        return service.sendNotification(n);
    }

    @GetMapping("/user/{userId}")
    public List<Notification> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    @PutMapping("/{id}/read")
    public Notification markAsRead(@PathVariable Long id) {
        return service.markAsRead(id);
    }
}
