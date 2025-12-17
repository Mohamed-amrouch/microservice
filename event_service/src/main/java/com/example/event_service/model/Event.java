

package com.example.event_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;






@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   

    private String title;
    private String description;
    private String location;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private String organizer;
    
    @ElementCollection
    private List<String> attachments; 
    
    
}
