// src/main/java/com/VILT/saraswathi/config/SecurityConfig.java
package com.vilt.saraswati.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

     private final JwtAuthFilter filter;
     public SecurityConfig(JwtAuthFilter filter)
     {
    	 this.filter=filter;
     }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**").permitAll()              // Allow auth APIs without token
                .requestMatchers("/api/teams/**").hasRole("PLAYER") // Player role required
                .requestMatchers("/api/organizer/team/**").hasRole("ORGANISER") // Organizer role required
                .anyRequest().authenticated()
            )
            .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}

