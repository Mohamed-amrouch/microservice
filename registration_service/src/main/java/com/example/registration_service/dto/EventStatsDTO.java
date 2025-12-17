package com.example.registration_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventStatsDTO {
    private Long eventId;
    private long total;
    private long registered;
    private long confirmed;
    private long cancelled;
}
