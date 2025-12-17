package com.example.registration_service.dto;
import java.time.LocalDateTime; // pour les dates


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Event {
 private Long id;
 private String title;
 private String description;
 private LocalDateTime startDate;
 private LocalDateTime endDate;
}