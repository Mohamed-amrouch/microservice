package com.example.event_service;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import com.example.event_service.model.Event;
import com.example.event_service.repository.EventRepository;
@EnableDiscoveryClient
@SpringBootApplication
@EnableFeignClients
public class EventServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventServiceApplication.class, args);
	}

	/* @Bean
    CommandLineRunner initDatabase(EventRepository eventRepository) {
        return args -> {

            Event event1 = Event.builder()
                    .title("Angular Workshop")
                    .description("Learn Angular basics and advanced topics")
                    .location("Algiers, Algeria")
                    .startDate(LocalDateTime.of(2025, 12, 20, 10, 0))
                    .endDate(LocalDateTime.of(2025, 12, 20, 17, 0))
                    .organizer("Amine")
                    .build();

            Event event2 = Event.builder()
                    .title("Spring Boot Microservices")
                    .description("Hands-on microservices development")
                    .location("Oran, Algeria")
                    .startDate(LocalDateTime.of(2025, 12, 22, 9, 0))
                    .endDate(LocalDateTime.of(2025, 12, 22, 16, 0))
                    .organizer("Sara")
                    .build();

            Event event3 = Event.builder()
                    .title("Data Science Bootcamp")
                    .description("Introduction to data analysis and machine learning")
                    .location("Constantine, Algeria")
                    .startDate(LocalDateTime.of(2025, 12, 25, 11, 0))
                    .endDate(LocalDateTime.of(2025, 12, 25, 18, 0))
                    .organizer("Mohamed")
                    .build();

            // Save all events
            eventRepository.save(event1);
            eventRepository.save(event2);
            eventRepository.save(event3);

           
        };
    }    */
}
