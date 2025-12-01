package com.example.demo.controller;

import com.example.demo.dto.AssignRoleRequest;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class AdminController {
	 private final UserService userService;
	    public AdminController(UserService userService) { this.userService = userService; }

	    @GetMapping("/users")
	    public ResponseEntity<List<User>> allUsers() {
	        var list = userService.findAll().stream().peek(u->u.setPassword(null)).collect(Collectors.toList());
	        return ResponseEntity.ok(list);
	    }

	    @PostMapping("/users")
	    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
	        var u = userService.register(user.getName(), user.getEmail(), user.getPassword(),
	                user.getRoles().stream().map(r->r.getName()).collect(Collectors.toSet()));
	        u.setPassword(null);
	        return ResponseEntity.ok(u);
	    }

	    @PutMapping("/users/{id}")
	    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User payload) {
	        var u = userService.updateUser(id, payload.getName(), payload.getEmail());
	        u.setPassword(null);
	        return ResponseEntity.ok(u);
	    }

	    @DeleteMapping("/users/{id}")
	    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
	        userService.deleteUser(id);
	        return ResponseEntity.noContent().build();
	    }

	    @PostMapping("/assign-role")
	    public ResponseEntity<?> assignRole(@Valid @RequestBody AssignRoleRequest req) {
	        userService.assignRoleToUser(req.getUserId(), req.getRoleId());
	        return ResponseEntity.ok(Map.of("status","role_assigned"));
	    }
}
