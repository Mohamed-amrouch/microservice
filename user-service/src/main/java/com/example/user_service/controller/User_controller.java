package com.example.user_service.controller;


import com.example.user_service.dto.LoginRequest;
import com.example.user_service.modele.User;
import com.example.user_service.services.UserService;

import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users" )
@CrossOrigin(origins = "http://localhost:4200")
public class User_controller {
	@Autowired
    private  UserService userService;

	@PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return userService.login(request.getName(), request.getPassword());
	}
    @PostMapping
    public User create(@RequestBody User user) {
        return userService.save(user);
    }

    @GetMapping
    public List<User> getAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public User getOne(@PathVariable Long id) {
        return userService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
