package com.example.employeeservice.controller;

import com.example.employeeservice.model.User;
import com.example.employeeservice.repository.UserRepository;
import com.example.employeeservice.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*") // ✅ Allow requests from Postman or frontend
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Register a new user
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User u) {
        if (u.getUsername() == null || u.getPassword() == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "username and password required"));
        }

        if (userRepo.findByUsername(u.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "username exists"));
        }

        u.setPassword(encoder.encode(u.getPassword()));
        userRepo.save(u);

        return ResponseEntity.ok(Map.of("msg", "registered successfully"));
    }

    // ✅ Login and return JWT token
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        if (username == null || password == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "username and password required"));
        }

        Optional<User> ou = userRepo.findByUsername(username);
        if (ou.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("error", "invalid username or password"));
        }

        User u = ou.get();
        if (!encoder.matches(password, u.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("error", "invalid username or password"));
        }

        String token = jwtUtil.generateToken(username);
        return ResponseEntity.ok(Map.of(
                "token", token,
                "username", username
        ));
    }
}
