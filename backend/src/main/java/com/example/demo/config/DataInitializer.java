package com.example.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Role;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.AuthService;

// Creates the first Admin/HR account on startup if it does not exist
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final AuthService authService;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    public DataInitializer(UserRepository userRepository, AuthService authService) {
        this.userRepository = userRepository;
        this.authService = authService;
    }

    @Override
    public void run(String... args) {
        String email = adminEmail.trim().toLowerCase();

        if (!userRepository.existsByEmail(email)) {
            authService.createAccount(
                    "System Admin", "ADMIN001", email, null, adminPassword, Role.ADMIN);
            System.out.println("Default admin created: " + email);
        }
    }
}