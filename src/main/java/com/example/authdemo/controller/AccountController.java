package com.example.authdemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// This controller is PROTECTED — you need a valid JWT to access it.
// This is what your real Wing Bank endpoints will look like.
@RestController
@RequestMapping("/api")
public class AccountController {

    // GET /api/me — returns the logged-in user's info from the token
    @GetMapping("/me")
    public ResponseEntity<Map<String, String>> getMe(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(Map.of(
                "email", userDetails.getUsername(),
                "message", "You are authenticated!"
        ));
    }

    // GET /api/accounts — example protected resource
    @GetMapping("/accounts")
    public ResponseEntity<Map<String, Object>> getAccounts(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(Map.of(
                "owner", userDetails.getUsername(),
                "accounts", new Object[]{
                        Map.of("id", "ACC-001", "type", "Savings", "balance", 1500.00),
                        Map.of("id", "ACC-002", "type", "Current", "balance", 3200.50)
                }
        ));
    }
}
