package com.example.employeeservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.employeeservice.model.User;
import com.example.employeeservice.model.Role;
import com.example.employeeservice.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class EmployeeServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployeeServiceApplication.class, args);
    }

    // create default users for testing (admin / admin123, user / user123)
    @Bean
    CommandLineRunner init(UserRepository userRepository, BCryptPasswordEncoder encoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User u = new User();
                u.setUsername("admin");
                u.setPassword(encoder.encode("admin123"));
                u.getRoles().add(new Role("ROLE_ADMIN"));
                userRepository.save(u);
            }
            if (userRepository.findByUsername("user").isEmpty()) {
                User u = new User();
                u.setUsername("user");
                u.setPassword(encoder.encode("user123"));
                u.getRoles().add(new Role("ROLE_USER"));
                userRepository.save(u);
            }
        };
    }
}
