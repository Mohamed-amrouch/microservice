package com.example.event_service.clients;

import com.example.event_service.dto.NotificationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "notification-service", url = "http://localhost:8084")
public interface NotificationClient {
    @PostMapping("/notifications")
    NotificationRequest sendNotification(NotificationRequest request);
}
