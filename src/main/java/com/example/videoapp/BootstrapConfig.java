package com.example.videoapp;

import com.example.videoapp.model.User;
import com.example.videoapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class BootstrapConfig {
    @Bean
    public CommandLineRunner runner(UserRepository userRepository, PasswordEncoder encoder){
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User u = new User();
                u.setUsername("admin");
                u.setPassword(encoder.encode("adminpass"));
                u.setRoles(Set.of("ROLE_ADMIN"));
                userRepository.save(u);
                System.out.println("✅ Created default admin: admin / adminpass");
            }
        };
    }
}
