package com.vilt.saraswati.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.beans.factory.annotation.Autowired;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

//	@Autowired
//    private  JwtAuthFilter jwtAuthFilter;

//    SecurityConfig(JwtAuthFilter jwtAuthFilter) {
//        this.jwtFilter = jwtAuthFilter;
//    }
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http
	        .csrf().disable()
	        .authorizeHttpRequests(auth -> auth
	        		.requestMatchers("/auth/**").permitAll()
	            .anyRequest().authenticated()
	        ).httpBasic(withDefaults());
	      //http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class) ;
	    return http.build();
	}

	//httpBasic(withDefaults()); this particular httpBasic method will tell appln to use spring Basic Auth rather than 
	//form based one, now this method configures the BasicAuthenticationFilter 
    //rather than UsernameAndPasswordFilter

//	
//	public AuthenticationManager authenticationManager()
//	{
//		return null;
//		
//	}
}
