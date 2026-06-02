package com.nlp.annotation.bootstrap;

import com.nlp.annotation.domain.entity.User;
import com.nlp.annotation.domain.enums.Role;
import com.nlp.annotation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.default.username:admin}")
    private String adminUsername;

    @Value("${admin.default.password:admin123}")
    private String adminPassword;

    @Value("${admin.default.email:admin@nlp-platform.com}")
    private String adminEmail;

    @Override
    public void run(String... args) throws Exception {
        log.info("Checking for existing Admin account...");
        
        boolean adminExists = userRepository.existsByRole(Role.ADMIN);

        if (!adminExists) {
            log.info("No Admin account found. Creating default Administrator...");
            
            User defaultAdmin = User.builder()
                    .username(adminUsername)
                    .password(passwordEncoder.encode(adminPassword))
                    .email(adminEmail)
                    .role(Role.ADMIN)
                    .build();
                    
            userRepository.save(defaultAdmin);
            log.info("Default Administrator created successfully (username: {})", adminUsername);
        } else {
            log.info("Admin account already exists. Skipping seeding.");
        }
    }
}
