package com.example.lostandfound.config;

import com.example.lostandfound.model.User;
import com.example.lostandfound.model.Role;
import com.example.lostandfound.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByEmail("admin@example.com")) {
                User u = User.builder()
                        .name("Admin")
                        .email("admin@example.com")
                        .password(passwordEncoder.encode("password"))
                        .role(Role.ADMIN)
                        .build();
                userRepository.save(u);
            }
        };
    }
}
