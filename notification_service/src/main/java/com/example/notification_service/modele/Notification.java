package com.example.notification_service.modele;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;       // User who receives the notification
    private String title;
    private String body;

    private boolean seen; // true = read, false = unread
    private LocalDateTime createdAt;
}



