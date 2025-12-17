package com.example.registration_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.registration_service.dto.UserResponse;

@FeignClient(name = "user-service", url = "http://localhost:8081")
	public interface UserClient {

	    @GetMapping("/users/{id}")
	    UserResponse getUser(@PathVariable Long id);
	}


