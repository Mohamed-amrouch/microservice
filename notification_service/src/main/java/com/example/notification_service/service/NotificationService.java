package com.example.notification_service.service;

import com.example.notification_service.modele.Notification;
import com.example.notification_service.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {
	@Autowired
    private  NotificationRepository repo;

    public Notification sendNotification(Notification n) {
        n.setReadStatus(false);
        n.setCreatedAt(LocalDateTime.now());
        return repo.save(n);
    }

    public List<Notification> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public Notification markAsRead(Long id) {
        Notification n = repo.findById(id).orElse(null);
        if (n != null) {
            n.setReadStatus(true);
            return repo.save(n);
        }
        return null;
    }
}
