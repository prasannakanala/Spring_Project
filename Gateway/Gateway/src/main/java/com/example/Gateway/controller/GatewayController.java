package com.example.Gateway.controller;

import org.apache.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GatewayController {

    @GetMapping("/fallback/team")
    public ResponseEntity<String> teamFallback() {
        return ResponseEntity.ok("Team Service is unavailable. Please try again later.");
    }

//    @GetMapping("/fallback/player")
//    public ResponseEntity<String> playerFallback() {
//        return ResponseEntity.ok("Player Service is unavailable. Please try again later.");
//    }
//
    @GetMapping("/fallback/tournament")
    public ResponseEntity<String> tournamentFallback() {
        return ResponseEntity.ok("Tournament Service is unavailable. Please try again later.");
    }
    
    @GetMapping("fallback/auth")
    public ResponseEntity<?> authFallback() {
        return ResponseEntity.status(HttpStatus.SC_SERVICE_UNAVAILABLE)
                             .body("UserAuth service is currently unavailable. Please try again later.");
    }
}
