package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.model.Role;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
	private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(String name, String email, String rawPassword, Set<String> roleNames) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already taken");
        }
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(rawPassword));

        Set<Role> roles = new HashSet<>();
        for (String rn : roleNames) {
            Role role = roleRepository.findByName(rn)
                    .orElseThrow(() -> new IllegalArgumentException("Role not found: " + rn));
            roles.add(role);
        }
        u.setRoles(roles);
        return userRepository.save(u);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public Optional<User> findById(Long id) { return userRepository.findById(id); }

    public User updateUser(Long id, String name, String email) {
        User u = userRepository.findById(id).orElseThrow(() -> new NoSuchElementException("User not found"));
        u.setName(name);
        u.setEmail(email);
        return userRepository.save(u);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public void assignRoleToUser(Long userId, Long roleId) {
        User u = userRepository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found"));
        Role r = roleRepository.findById(roleId).orElseThrow(() -> new NoSuchElementException("Role not found"));
        u.getRoles().add(r);
        userRepository.save(u);
    }
}
