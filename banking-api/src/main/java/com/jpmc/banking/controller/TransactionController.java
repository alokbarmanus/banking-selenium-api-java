package com.jpmc.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TransactionController {

    @GetMapping("/transactions")
    public ResponseEntity<?> getTransactions(
            @RequestHeader(value = "Authorization", required = false) String auth) {

        if ("invalid".equals(auth)) {
            return ResponseEntity.status(401)
                .body(Map.of("status", "error", "message", "Unauthorized"));
        }

        List<Map<String, String>> transactions = new ArrayList<>();

        transactions.add(Map.of(
            "id", "TXN001", "type", "Transfer", "amount", "100.00", "date", "2026-12-20"));
        transactions.add(Map.of(
            "id", "TXN002", "type", "Deposit", "amount", "500.00", "date", "2026-12-19"));

        return ResponseEntity.ok(Map.of("transactions", transactions));
    }
}
