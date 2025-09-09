package com.vilt.saraswati.util;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

import jakarta.annotation.PostConstruct;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final String secret;

    private SecretKey secretKey;
    private static JwtParser jwtParser;

    public JwtUtil(@Value("${jwt.secret}") String secret) {
        this.secret = Objects.requireNonNull(secret, "JWT secret must be provided");
    }

    @PostConstruct
    public void init() {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.jwtParser = Jwts.parserBuilder()
                .setSigningKey(this.secretKey)
                .build();
    }

    // ✅ Validate token signature & expiration
    public static boolean validateToken(String token) {
        try {
            jwtParser.parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    // ✅ Get all claims from token
    public Claims getAllClaims(String token) {
        return jwtParser.parseClaimsJws(token).getBody();
    }

    // ✅ Get username (subject) from token
    public String getUsername(String token) {
        return getAllClaims(token).getSubject();
    }

    // ✅ Extract roles from "role" claim and prefix with ROLE_ for Spring Security
    @SuppressWarnings("unchecked")
    public List<String> getRoles(String token) {
        Claims claims = getAllClaims(token);
        Object raw = claims.get("role");
        if (raw == null) return Collections.emptyList();

        List<String> roles;

        if (raw instanceof List<?>) {
            roles = ((List<?>) raw).stream()
                    .map(Objects::toString)
                    .map(r -> r.toUpperCase().startsWith("ROLE_") ? r.toUpperCase() : "ROLE_" + r.toUpperCase())
                    .collect(Collectors.toList());
        } else {
            // single string or comma-separated string
            roles = Arrays.stream(raw.toString().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(r -> r.toUpperCase().startsWith("ROLE_") ? r.toUpperCase() : "ROLE_" + r.toUpperCase())
                    .collect(Collectors.toList());
        }

        return roles;
    }

    // ✅ Build Spring Authentication from token
    public Authentication getAuthentication(String token) {
        String username = getUsername(token);
        List<GrantedAuthority> authorities = getRoles(token).stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());

        User principal = new User(username, "", authorities);
        return new UsernamePasswordAuthenticationToken(principal, token, authorities);
    }
}
