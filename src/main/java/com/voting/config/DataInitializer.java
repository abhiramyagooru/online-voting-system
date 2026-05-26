package com.voting.config;

import com.voting.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserService userService) {
        return args -> {
            try {
                // Initialize default Admin
                userService.registerNewUser("admin", "admin", "ROLE_ADMIN");
                // Initialize default User
                userService.registerNewUser("user", "user", "ROLE_USER");
                System.out.println("Default users created: admin/admin, user/user");
            } catch (Exception e) {
                System.out.println("Users already exist");
            }
        };
    }
}
