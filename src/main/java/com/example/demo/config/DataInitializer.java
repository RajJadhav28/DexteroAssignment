package com.example.demo.config;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.Task;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInitializer {
    
    @Bean
    CommandLineRunner init(RoleRepository roleRepo,
                           UserRepository userRepo,
                           TaskRepository taskRepo,
                           PasswordEncoder passwordEncoder) {
        return args -> {
            // Create roles if they don't exist
            Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName("ROLE_ADMIN");
                    return roleRepo.save(role);
                });
            
            Role managerRole = roleRepo.findByName("ROLE_MANAGER")
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName("ROLE_MANAGER");
                    return roleRepo.save(role);
                });
            
            Role userRole = roleRepo.findByName("ROLE_USER")
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName("ROLE_USER");
                    return roleRepo.save(role);
                });

            // Create admin user if doesn't exist
            if (userRepo.findByEmail("admin@example.com").isEmpty()) {
                User admin = new User();
                admin.setName("Admin One");
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("Admin123"));
                Set<Role> adminRoles = new HashSet<>();
                adminRoles.add(adminRole);
                admin.setRoles(adminRoles);
                userRepo.save(admin);
            }

            // Create manager user if doesn't exist
            if (userRepo.findByEmail("manager@example.com").isEmpty()) {
                User manager = new User();
                manager.setName("Manager One");
                manager.setEmail("manager@example.com");
                manager.setPassword(passwordEncoder.encode("Manager123"));
                Set<Role> managerRoles = new HashSet<>();
                managerRoles.add(managerRole);
                manager.setRoles(managerRoles);
                userRepo.save(manager);
            }

            // Create regular user if doesn't exist
            if (userRepo.findByEmail("user1@example.com").isEmpty()) {
                User user1 = new User();
                user1.setName("User One");
                user1.setEmail("user1@example.com");
                user1.setPassword(passwordEncoder.encode("User12345"));
                Set<Role> user1Roles = new HashSet<>();
                user1Roles.add(userRole);
                user1.setRoles(user1Roles);
                userRepo.save(user1);
            }

            // Create sample task if no tasks exist
            User user1 = userRepo.findByEmail("user1@example.com").orElseThrow();
            if (taskRepo.count() == 0) {
                Task task = new Task();
                task.setTitle("Sample task");
                task.setDescription("Complete onboarding");
                task.setAssignedTo(user1);
                task.setCompleted(false);
                taskRepo.save(task);
            }
        };
    }
}