package com.vilt.saraswati.config;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.vilt.saraswati.model.User;
import com.vilt.saraswati.repository.UserRepository;
import com.vilt.saraswati.service.AuthUserDetailsServiceImpl;
import com.vilt.saraswati.service.UserService;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {//only once for each request


    private final JwtUtil jwtUtil;
    private final AuthUserDetailsServiceImpl authUserDetailsService;

    public JwtAuthFilter(JwtUtil jwtUtil, AuthUserDetailsServiceImpl authUserDetailsService) {
        this.jwtUtil = jwtUtil;
        this.authUserDetailsService = authUserDetailsService;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,FilterChain filterChain) throws ServletException, IOException {
    	
    	String path = request.getServletPath();
    	if (path.equals("/auth") ||  path.equals("/auth/login") || path.equals("/auth/register")) {
    	    filterChain.doFilter(request, response);
    	    return;
    	}


    	
            String token = jwtUtil.extractToken(request);
            try{
	            if (token != null  )
	            {
	            	jwtUtil.validateToken(token);
	                String username = jwtUtil.extractUsername(token);
	                UserDetails user = authUserDetailsService.loadUserByUsername(username);
	                if (user != null)
	                {
	                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
	                        user, null, user.getAuthorities());
	                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                    
	                  //Without this step, every request would be treated as unauthenticated.
	                    SecurityContextHolder.getContext().setAuthentication(auth);
	                }
	            }
	            filterChain.doFilter(request,response);//call the next filter in sequence
        } catch (ExpiredJwtException ex) {
            request.setAttribute("exception", ex);
            SecurityContextHolder.clearContext();
            throw new ServletException("Token expired", ex);
        } catch (JwtException ex) {
            request.setAttribute("exception", ex);
            SecurityContextHolder.clearContext();
            throw new ServletException("Invalid token", ex);
        }
    }
}

