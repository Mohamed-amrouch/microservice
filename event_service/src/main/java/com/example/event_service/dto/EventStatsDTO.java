package com.example.event_service.dto;

import lombok.Data;

@Data
public class EventStatsDTO {
    private Long eventId;
    private long total;
    private long registered;
    private long confirmed;
    private long cancelled;
}
