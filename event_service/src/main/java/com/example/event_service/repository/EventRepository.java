package com.example.event_service.repository;

import com.example.event_service.model.Event;

import feign.Param;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EventRepository extends JpaRepository<Event, Long> {
	 List<Event> findByOrganizer(String organizer);
	 List<Event> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
	            String title, String description);

	    List<Event> findByLocationContainingIgnoreCase(String location);

	    List<Event> findByStartDateBetween(LocalDateTime start, LocalDateTime end);
	    @Query("""
	            SELECT e FROM Event e
	            WHERE (:keyword IS NULL OR LOWER(e.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
	               OR LOWER(e.description) LIKE LOWER(CONCAT('%', :keyword, '%')))
	            AND (:location IS NULL OR LOWER(e.location) LIKE LOWER(CONCAT('%', :location, '%')))
	            AND (:startDate IS NULL OR e.startDate >= :startDate)
	            AND (:endDate IS NULL OR e.endDate <= :endDate)
	        """)
	  
	    List<Event> search(
	        @Param("keyword") String keyword,
	        @Param("location") String location,
	        @Param("startDate") LocalDateTime startDate,
	        @Param("endDate") LocalDateTime endDate
	    );
	}

