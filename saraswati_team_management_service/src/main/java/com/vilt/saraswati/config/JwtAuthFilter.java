package com.vilt.saraswati.config;

import java.io.IOException;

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

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;

/**
 * Filter to check Authorization header, validate JWT and set Authentication.
 */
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

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);

            try {
                if (jwtUtil.validateToken(token)) {
                    Authentication authentication = jwtUtil.getAuthentication(token);
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                } else {
                    throw new JwtException("Token is not valid");
                }
            } catch (JwtException ex) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                String body = String.format(
                    "{\"error\": \"Unauthorized\", \"message\": \"%s\"}", ex.getMessage()
                );
                response.getWriter().write(body);
                return;  // Stop further filter chain processing
            }
        }

        filterChain.doFilter(request, response);
    }
    
//    @Override
//    protected void doFilterInternal(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            FilterChain filterChain) throws ServletException, IOException {
//
//        String header = request.getHeader("Authorization");
//
//        if (header != null && header.startsWith("Bearer ")) {
//            String token = header.substring(7);
//
//            try {
//                if (jwtUtil.validateToken(token)) {
//                    Authentication authentication = jwtUtil.getAuthentication(token);
//                    // Extract Organizer ID from claims
//                    Claims claims = jwtUtil.getAllClaims(token);
//                    Long organizerId = Long.parseLong(claims.get("organizerId").toString());
//
//                    // Store in Security Context with custom details
//                    CustomUserDetails principal = new CustomUserDetails(
//                            authentication.getName(),
//                            authentication.getAuthorities(),
//                            organizerId
//                    );
//
//                    Authentication auth = new UsernamePasswordAuthenticationToken(
//                            principal, token, authentication.getAuthorities());
//
//                    SecurityContextHolder.getContext().setAuthentication(auth);
//                } else {
//                    throw new JwtException("Token is not valid");
//                }
//            } catch (JwtException ex) {
//                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                response.setContentType("application/json");
//                String body = String.format(
//                    "{\"error\": \"Unauthorized\", \"message\": \"%s\"}", ex.getMessage()
//                );
//                response.getWriter().write(body);
//                return;
//            }
//        }
//
//        filterChain.doFilter(request, response);
//    }


}
