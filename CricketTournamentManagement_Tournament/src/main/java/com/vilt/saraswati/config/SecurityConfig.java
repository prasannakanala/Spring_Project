package com.vilt.saraswati.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // 🎯 Tournaments
                .requestMatchers(HttpMethod.GET, "/tournaments/**").hasAnyRole("ADMIN", "ORGANISER", "PLAYER")
                .requestMatchers(HttpMethod.POST, "/tournaments/**").hasAnyRole("ADMIN", "ORGANISER")
                .requestMatchers(HttpMethod.PUT, "/tournaments/**").hasAnyRole("ADMIN", "ORGANISER")
                .requestMatchers(HttpMethod.DELETE, "/tournaments/**").hasAnyRole("ADMIN", "ORGANISER")

                // 🎯 Tournament Teams
                .requestMatchers(HttpMethod.GET, "/tournament-teams/**").hasAnyRole("ADMIN", "ORGANISER")
                .requestMatchers(HttpMethod.POST, "/tournament-teams/**").hasAnyRole("ADMIN", "ORGANISER")
                .requestMatchers(HttpMethod.DELETE, "/tournament-teams/**").hasAnyRole("ADMIN", "ORGANISER")

                // 🎯 Admin-only endpoints (if you add later)
//                .requestMatchers("/admin/**").hasRole("ADMIN")

                // 🎯 Eureka/Actuator endpoints (health checks)
                .requestMatchers("/actuator/**", "/eureka/**").permitAll()

                // Any other request → must be authenticated
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
