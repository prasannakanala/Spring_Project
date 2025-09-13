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

                        // ======================
                        // PlayerController rules
                        // ======================

                        // Registration → only PLAYER
                        .requestMatchers(HttpMethod.POST, "/api/players/register").hasRole("PLAYER")

                        // Editing personal details → only PLAYER
                        .requestMatchers(HttpMethod.PUT, "/api/players/*/email").hasRole("PLAYER")
                        .requestMatchers(HttpMethod.PUT, "/api/players/*/contact").hasRole("PLAYER")

                        // Other updates → ADMIN or PLAYER
                        .requestMatchers(HttpMethod.PUT, "/api/players/**").hasAnyRole("ADMIN", "PLAYER")

                        // Get players → ADMIN or PLAYER
                        .requestMatchers(HttpMethod.GET, "/api/players/**").hasAnyRole("ADMIN", "PLAYER","ORGANISER")

                        // Delete players → ADMIN only
                        .requestMatchers(HttpMethod.DELETE, "/api/players/**").hasRole("ADMIN")


                        // ======================
                        // PlayerStatsController rules
                        // ======================

                        // Viewing stats → anyone
                        .requestMatchers(HttpMethod.GET, "/api/playerStats/**").permitAll()

                        // Editing stats → only ADMIN
                        .requestMatchers(HttpMethod.PUT, "/api/playerStats/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/playerStats/**").hasRole("ADMIN")


                        // Any other requests → authenticated
                        .anyRequest().authenticated()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler(new CustomAccessDeniedHandler())
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
