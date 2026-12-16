
package org.example.config;

import org.example.entity.AppUser;
import org.example.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DefaultUsersInitializer {

    @Value("${app.security.admin-password}")
    private String adminPassword;

    @Value("${app.security.user-password}")
    private String userPassword;

    @Bean
    public CommandLineRunner initializeUsers(
            AppUserRepository repository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!repository.existsByUsername("admin")) {
                AppUser admin = new AppUser(
                        "admin",
                        passwordEncoder.encode(adminPassword),
                        "ADMIN"
                );

                repository.save(admin);
            }

            if (!repository.existsByUsername("user")) {
                AppUser user = new AppUser(
                        "user",
                        passwordEncoder.encode(userPassword),
                        "USER"
                );

                repository.save(user);
            }
        };
    }
}
