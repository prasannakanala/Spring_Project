package com.vilt.saraswati.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "user-auth-service")
public interface AuthClient {
    @GetMapping("/auth/validate")
    ResponseEntity<String> validateToken(@RequestHeader("Authorization") String token);
}
