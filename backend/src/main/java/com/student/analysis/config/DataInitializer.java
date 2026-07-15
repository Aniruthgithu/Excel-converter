package com.student.analysis.config;

import com.student.analysis.entity.User;
import com.student.analysis.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByEmail("admin@college.edu").isEmpty()) {
            User admin = User.builder()
                    .email("admin@college.edu")
                    .password(passwordEncoder.encode("password")) // The prompt asked to test with 'password'
                    .role("ADMIN")
                    .build();
            userRepository.save(admin);
            System.out.println("Admin user initialized.");
        }
    }
}
