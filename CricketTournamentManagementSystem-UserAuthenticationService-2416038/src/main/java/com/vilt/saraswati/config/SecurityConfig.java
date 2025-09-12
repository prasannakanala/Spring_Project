package com.vilt.saraswati.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.vilt.saraswati.service.AuthUserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	
	@Autowired
	private AuthUserDetailsServiceImpl authUserDetailsService;

	
	@Bean
	JwtAuthFilter jwtAuthFilter(JwtUtil jwtUtil, AuthUserDetailsServiceImpl authUserDetailsService) {
	    return new JwtAuthFilter(jwtUtil, authUserDetailsService);
	}

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter) throws Exception {
	    http
	        .csrf(csrf -> csrf.disable())
	        .exceptionHandling(e -> e.authenticationEntryPoint(jwtAuthenticationEntryPoint))
	        .authorizeHttpRequests(auth -> auth
	        		// Public endpoints
	                .requestMatchers(HttpMethod.GET, "/auth").permitAll()
	                .requestMatchers(HttpMethod.POST, "/auth/register").permitAll()
	                .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()

	                // Profile -> only for logged-in users with role ADMIN, ORGANISER, PLAYER
	                .requestMatchers(HttpMethod.GET, "/auth/users/profile")
	                    .hasAnyAuthority("ROLE_ADMIN", "ROLE_ORGANISER", "ROLE_PLAYER")

	                // Admin APIs
	                .requestMatchers(HttpMethod.GET, "/admin/**").hasRole("ADMIN")
	                .requestMatchers(HttpMethod.DELETE, "/admin/**").hasRole("ADMIN")
	                .requestMatchers(HttpMethod.PUT, "/admin/users/**").hasAnyRole("ORGANISER", "PLAYER")

	                // any other request needs authentication
	                .anyRequest().authenticated()
	        	)

	        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

	    return http.build();
	}


	//httpBasic(withDefaults()); this particular httpBasic method will tell appln to use spring Basic Auth rather than 
	//form based one, now this method configures the BasicAuthenticationFilter 
    //rather than UsernameAndPasswordFilter

	
	
	// AuthenticationManager - other components  use it to authenticate users.
	//AuthenticationConfiguration - holds the current authentication setup and allows us to get the default AuthenticationManager
	//instead of building AuthenticationManagerBuilder
	 @Bean
	    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
	        return authConfig.getAuthenticationManager();
	    }
}
