package com.example.demo.controller;

import com.example.demo.model.Task;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
	private final UserRepository userRepository;
    private final TaskService taskService;

    public UserController(UserRepository userRepository, TaskService taskService) {
        this.userRepository = userRepository;
        this.taskService = taskService;
    }

    @GetMapping("/me")
    public ResponseEntity<User> myProfile(Authentication auth) {
        String email = auth.getName();
        var user = userRepository.findByEmail(email).orElseThrow();
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/tasks")
    public ResponseEntity<List<Task>> myTasks(Authentication auth) {
        var user = userRepository.findByEmail(auth.getName()).orElseThrow();
        return ResponseEntity.ok(taskService.findTasksForUser(user));
    }
}
