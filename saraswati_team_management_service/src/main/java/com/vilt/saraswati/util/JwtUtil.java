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

/**
 * Utility to validate and parse JWTs issued by your auth-service (HS256).
 * Expects a claim named "role" that contains a list of role strings (e.g. ["ROLE_ADMIN"]).
 */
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

    /**
     * Validates the token signature and expiration.
     * @param token raw JWT (without "Bearer " prefix)
     * @return true if valid (signature ok and not expired), false otherwise
     */
    public boolean validateToken(String token) {
        try {
            jwtParser.parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            // token invalid (expired, signature invalid, malformed, etc.)
            return false;
        }
    }

    /**
     * Parse and return all claims. This will throw JwtException for invalid token.
     */
    public Claims getAllClaims(String token) {
        return jwtParser.parseClaimsJws(token).getBody();
    }

    /**
     * Return subject (username).
     */
    public String getUsername(String token) {
        return getAllClaims(token).getSubject();
    }

    /**
     * Extract roles from the "role" claim.
     * Accepts:
     *  - a List<?> (e.g. ["ROLE_ADMIN"])
     *  - a single String  (e.g. "ROLE_ADMIN" or "ROLE_ADMIN,ROLE_USER")
     */
    @SuppressWarnings("unchecked")
    public List<String> getRoles(String token) {
        Claims claims = getAllClaims(token);
        Object raw = claims.get("role");
        if (raw == null) return Collections.emptyList();

        if (raw instanceof List<?>) {
            return ((List<?>) raw).stream()
                    .map(Objects::toString)
                    .collect(Collectors.toList());
        }

        // if it's a single string (maybe comma separated)
        String asString = raw.toString();
        if (asString.contains(",")) {
            return Arrays.stream(asString.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
        }
        return List.of(asString);
    }

    /**
     * Build a Spring Authentication from the token. The authorities are created from the
     * raw strings returned by getRoles(...) (e.g. "ROLE_ADMIN").
     */
    public Authentication getAuthentication(String token) {
        String username = getUsername(token);
        List<GrantedAuthority> authorities = getRoles(token).stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());

        // principal can be a simple Spring Security User with username + authorities
        User principal = new User(username, "", authorities);
        return new UsernamePasswordAuthenticationToken(principal, token, authorities);
    }
    public Long getOrganizerId(String token) {
        Claims claims = getAllClaims(token);
        Object id = claims.get("organizerId");
        if (id != null) {
            return Long.valueOf(id.toString());
        }
        throw new JwtException("Organizer ID missing in token");
    }

    public String getOrganizerName(String token) {
        Claims claims = getAllClaims(token);
        Object name = claims.get("organizerName");
        if (name != null) {
            return name.toString();
        }
        throw new JwtException("Organizer name missing in token");
    }

}
