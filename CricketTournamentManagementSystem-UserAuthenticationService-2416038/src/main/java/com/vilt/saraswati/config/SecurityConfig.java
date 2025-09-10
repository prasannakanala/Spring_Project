package com.vilt.saraswati.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.vilt.saraswati.service.AuthUserDetailsServiceImpl;
import com.vilt.saraswati.service.UserService;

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
	        		.requestMatchers("/").permitAll()
	            .requestMatchers("/auth/**","/user").permitAll()
	            .requestMatchers("/user/users/**").hasAnyRole("ADMIN","ORGANISER")
	            .requestMatchers("/tournaments/**").hasRole("ADMIN")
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
