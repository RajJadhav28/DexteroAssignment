package com.example.demo.controller;
import com.example.demo.dto.AuthRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.service.AuthService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Set;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
	 private final AuthService authService;
	    private final UserService userService;

	    public AuthController(AuthService authService, UserService userService) {
	        this.authService = authService;
	        this.userService = userService;
	    }

	    @PostMapping("/login")
	    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest req) {
	        String token = authService.authenticate(req.getEmail(), req.getPassword());
	        return ResponseEntity.ok().body(Map.of("token", token));
	    }

	    @PostMapping("/register")
	    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
	        var user = userService.register(req.getName(), req.getEmail(), req.getPassword(), Set.of("ROLE_USER"));
	        user.setPassword(null);
	        return ResponseEntity.ok(user);
	    }
}
