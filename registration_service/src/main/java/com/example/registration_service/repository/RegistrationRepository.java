package com.example.registration_service.repository;

import com.example.registration_service.modele.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
	 List<Registration> findByEventId(Long eventId);
	    List<Registration> findByUserId(Long userId);
   
	    Registration findByEventIdAndUserId(Long eventId, Long userId);
    
	    boolean existsByEventIdAndUserId(Long eventId, Long userId);
}
