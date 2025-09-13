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
    private JwtParser jwtParser;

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

    public boolean validateToken(String token) {
        try {
            jwtParser.parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    public Claims getAllClaims(String token) {
        return jwtParser.parseClaimsJws(token).getBody();
    }

    public String getUsername(String token) {
        return getAllClaims(token).getSubject();
    }

    public List<String> getRoles(String token) {
        Claims claims = getAllClaims(token);
        Object raw = claims.get("role");
        if (raw == null) return Collections.emptyList();

        if (raw instanceof List<?>) {
            return ((List<?>) raw).stream()
                    .map(Objects::toString)
                    .collect(Collectors.toList());
        }

        String asString = raw.toString();
        if (asString.contains(",")) {
            return Arrays.stream(asString.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
        }
        return List.of(asString);
    }

    public Authentication getAuthentication(String token) {
        String username = getUsername(token);
        List<GrantedAuthority> authorities = getRoles(token).stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());

        User principal = new User(username, "", authorities);

        Claims claims = getAllClaims(token);
        Object userIdObj = claims.get("userId");  // <-- Extract "userId" (not "organizerId")

        if (userIdObj == null) {
            throw new IllegalArgumentException("Invalid token: userId (organizerId) is missing");
        }

        Long organizerId = Long.parseLong(userIdObj.toString());  // Treat userId as organizerId

        Map<String, Object> details = new HashMap<>();
        details.put("organizerId", organizerId);

        return new UsernamePasswordAuthenticationToken(principal, token, authorities) {{
            setDetails(details);
        }};
    }



}
