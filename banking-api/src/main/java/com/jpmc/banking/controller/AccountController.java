package com.jpmc.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class AccountController {

    @GetMapping("/summary")
    public ResponseEntity<Map<String, String>> getSummary() {
        return ResponseEntity.ok(
            Map.of("accountNumber", "ACC-00123456", "balance", "5,250.00"));
    }
}
