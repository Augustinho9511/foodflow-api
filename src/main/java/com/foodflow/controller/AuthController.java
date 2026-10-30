package com.foodflow.controller;

import com.foodflow.dto.login.LoginRequestDTO;
import com.foodflow.model.entity.User;
import com.foodflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO loginDTO) {
        User user = userRepository.findByEmail(loginDTO.getEmail());

        if (user == null) {
            return ResponseEntity.status(401).body("Email not found!");
        }

        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Incorrect password!");
        }

        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("token", "fake-jwt-token-foodflow");

        java.util.Map<String, Object> userData = new java.util.HashMap<>();
        userData.put("id", user.getId());
        userData.put("name", user.getName());
        userData.put("email", user.getEmail());
        userData.put("role", user.getRole());
        response.put("user", userData);
        response.put("role", user.getRole());

        return ResponseEntity.ok(response);
    }
}