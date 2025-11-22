package com.tss.auth.config;

import com.tss.auth.entity.User;
import com.tss.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if users already exist
        if (userRepository.count() > 0) {
            log.info("Users already exist in database. Skipping initialization.");
            return;
        }

        log.info("Initializing database with test users...");

        User priyank = new User();
        priyank.setUsername("priyank");
        priyank.setPassword(passwordEncoder.encode("priyank123"));
        priyank.setEmail("priyank@example.com");
        userRepository.save(priyank);
        log.info("Created user: priyank");

        User rishit = new User();
        rishit.setUsername("rishit");
        rishit.setPassword(passwordEncoder.encode("rishit123"));
        rishit.setEmail("rishit@example.com");
        userRepository.save(rishit);
        log.info("Created user: rishit");

        User ashish = new User();
        ashish.setUsername("ashish");
        ashish.setPassword(passwordEncoder.encode("ashish123"));
        ashish.setEmail("ashish@example.com");
        userRepository.save(ashish);
        log.info("Created user: ashish");

      
      
    }
}
