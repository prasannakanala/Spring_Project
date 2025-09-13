package com.vilt.saraswati.config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.vilt.saraswati.util.JwtUtil;

import io.jsonwebtoken.JwtException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String path = request.getRequestURI();  // <-- Changed from getServletPath()

        // Skip JWT validation for login and register endpoints
        if (path.contains("/auth/register") || path.contains("/auth/login")) {
            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);

            try {
                if (jwtUtil.validateToken(token)) {
                    Authentication authentication = jwtUtil.getAuthentication(token);

                    // Add optional organizer claims if present
                    Map<String, Object> details = new HashMap<>();
                    try {
                        details.put("organizerId", jwtUtil.getOrganizerId(token));
                        details.put("organizerName", jwtUtil.getOrganizerName(token));
                    } catch (JwtException ignored) {
                        // Optional: ignore missing organizer info
                    }

                    ((UsernamePasswordAuthenticationToken) authentication).setDetails(details);
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                } else {
                    throw new JwtException("Token is invalid or expired");
                }
            } catch (JwtException ex) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                String body = String.format(
                    "{\"error\": \"Unauthorized\", \"message\": \"%s\"}", ex.getMessage()
                );
                response.getWriter().write(body);
                return;
            }
        } else {
            // No Authorization header at all -> reject for protected endpoints
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write(
                "{\"error\": \"Unauthorized\", \"message\": \"Token missing or invalid.\"}"
            );
            return;
        }

        filterChain.doFilter(request, response);
    }
}
