package com.javamasterpro.config;

import com.javamasterpro.model.User;
import com.javamasterpro.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                userRepository.save(new User("admin", passwordEncoder.encode("admin123"), "ADMIN", "admin@javamasterpro.com"));
            }
            if (userRepository.findByUsername("student").isEmpty()) {
                userRepository.save(new User("student", passwordEncoder.encode("student123"), "STUDENT", "student@javamasterpro.com"));
            }
        };
    }
}
