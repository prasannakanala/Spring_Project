package com.vilt.saraswati.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.vilt.saraswati.model.Role;
import com.vilt.saraswati.model.User;
import com.vilt.saraswati.repository.UserRepository;

@Component
public class AdminInitializer implements CommandLineRunner {

    @Autowired 
    private UserRepository userRepository;
    @Autowired 
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUsername("reethika")) {
            User admin = new User();
            admin.setUsername("reethika");
            admin.setEmail("reethika@gmail.com");
            admin.setPassword(passwordEncoder.encode("adminPass"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);
            System.out.println("Admin user created.");
        } else {
            System.out.println("Admin user already exists. Skipping creation.");
        }
    }
}

