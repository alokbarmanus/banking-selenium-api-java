package com.jpmc.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TransferController {

    @PostMapping("/transfer")
    public ResponseEntity<Map<String, String>> transfer(@RequestBody Map<String, String> body) {
        String toAccount = body.get("toAccount");

        if (toAccount != null && toAccount.contains("INVALID")) {
            return ResponseEntity.status(400)
                .body(Map.of("status", "error", "message", "Insufficient funds"));
        } else {
            return ResponseEntity.ok(
                Map.of("status", "success", "message", "Transfer completed"));
        }
    }
}
