package com.example.user_service;
import com.example.user_service.repsitory.User_repository;
import com.example.user_service.modele.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
@EnableDiscoveryClient
@SpringBootApplication
@EnableFeignClients
public class UserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
	}
@Bean
	CommandLineRunner commandLineRunner(User_repository userrep) {
		return args -> {
			/* userrep.save(new User(null, "Mohamed", "mouhamed@email.com", "pass123", "participant"));
			userrep.save(new User(null, "Amine", "amine@email.com", "pass456", "organizer"));
			userrep.save(new User(null, "Lynda", "Lynda@email.com", "pass789", "participant")); */
		} ;
	}
}
  