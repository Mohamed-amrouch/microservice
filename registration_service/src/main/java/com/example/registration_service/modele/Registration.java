package com.example.registration_service.modele;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "registrations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId;       // Event ID from Event Service
    private Long userId;        // User ID from User Service
    private String status;      // REGISTERED, CONFIRMED, CANCELLED
    
    

}

