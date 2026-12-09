package com.example.cafeordersystem.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.cafeordersystem.entity.User;
import com.example.cafeordersystem.repository.UserRepository;

import jakarta.transaction.Transactional;

@Component
public class DemoAccountInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Environment environment;

    public DemoAccountInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder,
            Environment environment) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.environment = environment;
    }

    @Override
    @Transactional
    public void run(String... args) {
        activateDemoAccount("testcustomer", "CAFE_CUSTOMER_PASSWORD");
        activateDemoAccount("testadmin", "CAFE_ADMIN_PASSWORD");
    }

    private void activateDemoAccount(String username, String environmentName) {
        String password = environment.getProperty(environmentName);

        if (password == null || password.isBlank()) {
            return;
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("学習用ユーザーが存在しません：" + username));
        if (user.isEnabled()) {
            return;
        }

        String passwordHash = passwordEncoder.encode(password);
        user.activateWithPasswordHash(passwordHash);
        userRepository.save(user);
    }

}
