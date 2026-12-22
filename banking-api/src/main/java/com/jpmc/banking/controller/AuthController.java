package com.jpmc.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> body) {
        String password = body.get("password");

        if ("admin123".equals(password)) {
            return ResponseEntity.ok(
                Map.of("status", "success", "username", "Admin"));
        } else {
            return ResponseEntity.status(401)
                .body(Map.of("status", "error", "message", "Invalid credentials"));
        }
    }
}
