//package com.VILT.saraswathi.config;
//
//import com.VILT.saraswathi.util.JwtUtil;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.http.HttpHeaders;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.stream.Collectors;
//
//@Component
//public class JwtAuthFilter extends OncePerRequestFilter {
//
//    private final JwtUtil jwt;
//
//    public JwtAuthFilter(JwtUtil jwt) {
//        this.jwt = jwt;
//    }
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
//            throws ServletException, IOException {
//
//        String auth = req.getHeader(HttpHeaders.AUTHORIZATION);
//        if (auth != null && auth.startsWith("Bearer ")) {
//            String token = auth.substring(7);
//
//            if (jwt.isValid(token)) {
//                String userId = jwt.getSubject(token);
//                var roles = jwt.getRoles(token).stream()
//                        .map(r -> new SimpleGrantedAuthority("ROLE_" + r))
//                        .collect(Collectors.toList());
//
//                var authentication = new UsernamePasswordAuthenticationToken(userId, null, roles);
//                SecurityContextHolder.getContext().setAuthentication(authentication);
//            }
//        }
//        chain.doFilter(req, res);
//    }
//}
package com.vilt.saraswati.config;


