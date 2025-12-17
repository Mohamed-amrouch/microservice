package com.example.registration_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ParticipantDTO {
    private Long userId;
    private String username;
    private String email;
    private String status;
}
