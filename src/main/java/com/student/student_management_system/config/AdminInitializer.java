package com.student.student_management_system.config;

import com.student.student_management_system.entity.User;
import com.student.student_management_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner createAdmin(
            UserRepository userRepository,
            BCryptPasswordEncoder passwordEncoder,
            @Value("${ADMIN_USERNAME:}") String username,
            @Value("${ADMIN_EMAIL:}") String email,
            @Value("${ADMIN_PASSWORD:}") String password) {

        return args -> {
            if (username.isBlank() || email.isBlank() || password.isBlank()) {
                return;
            }

            if (userRepository.findByUsername(username).isPresent()) {
                return;
            }

            User admin = new User()
                    .setUsername(username)
                    .setEmail(email)
                    .setPassword(passwordEncoder.encode(password))
                    .setRole("ADMIN");

            userRepository.save(admin);

            System.out.println("ADMIN ACCOUNT CREATED");
        };
    }
}