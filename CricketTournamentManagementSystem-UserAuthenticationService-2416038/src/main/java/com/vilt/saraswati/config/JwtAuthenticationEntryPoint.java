package com.vilt.saraswati.config;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException {
    	Throwable cause = (Throwable) request.getAttribute("exception");

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");

        if (cause instanceof io.jsonwebtoken.ExpiredJwtException) {
            response.getWriter().write("{\"error\": \"Token expired. Please login again.\"}");
        } else if (cause instanceof io.jsonwebtoken.JwtException) {
            response.getWriter().write("{\"error\": \"Invalid token. Please check your credentials.\"}");
        } else {
            response.getWriter().write("{\"error\": \"Unauthorized - Token missing or invalid.\"}");
        }
    
    }
}