package com.example.user_service.repsitory;

import com.example.user_service.modele.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface User_repository extends JpaRepository<User, Long> {
	 Optional<User> findByEmail(String email);

	Optional<User> findByName(String name);
}
