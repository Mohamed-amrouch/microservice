package com.example.registration_service.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationDTO {
    private Long eventId;
    private String eventTitle;
    private String eventDescription;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String status;
}

