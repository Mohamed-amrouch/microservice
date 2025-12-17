package com.example.user_service.services;

import com.example.user_service.modele.User;
import com.example.user_service.repsitory.User_repository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
	@Autowired
    private  User_repository userRepository;
    ///
	public User login(String name, String password) {
	    User user = userRepository.findByName(name)
	        .orElseThrow(() -> new RuntimeException("User not found"));

	    if (!user.getPassword().equals(password)) {
	        throw new RuntimeException("Invalid password");
	    }

	    return user;
	}
    //////
	
	public User save(User u) {
        return userRepository.save(u);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
