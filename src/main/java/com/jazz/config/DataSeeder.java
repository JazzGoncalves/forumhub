package com.jazz.config;

import com.jazz.domain.user.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(AppUserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByLogin("admin").isEmpty()) {
                var user = AppUser.builder()
                        .login("admin")
                        .password(encoder.encode("123456"))
                        .role(UserRole.ADMIN)
                        .build();
                repo.save(user);
            }
        };
    }
}
