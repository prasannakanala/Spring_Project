package com.vilt.saraswati.config;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.vilt.saraswati.dto.LoginDto;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class JwtUtil {

	private final String secret;

    private SecretKey secretKey;
    private JwtParser jwtParser;

    public JwtUtil(@Value("${jwt.secret}") String secret) {
        this.secret = Objects.requireNonNull(secret, "JWT secret must be provided");
    }

    @PostConstruct
    public void init() {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.jwtParser = Jwts.parserBuilder()
                .setSigningKey(this.secretKey)
                .build();
    }
    
    
    public String generateToken(Authentication authentication) {

		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		List<String> roles = userDetails
				.getAuthorities().stream()
				.map(GrantedAuthority::getAuthority) // Extract																						// "ROLE_ADMIN"
				.toList();
		return Jwts.builder()
				.setSubject(userDetails.getUsername())
				.claim("role", roles).setIssuedAt(new Date())
				.claim("userId", ((UserPrinciple) userDetails).getUserId())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
				.signWith(secretKey, SignatureAlgorithm.HS256) // secure signing
				.compact();
	}

    
    private Claims extractAllClaims(String token) {
    	 return jwtParser.parseClaimsJws(token).getBody();

	}

	public Boolean isTokenExpired(String token) {
		return extractAllClaims(token).getExpiration().before(new Date());
	}

	
	public Date extractExpiration(String token)
	{
		return extractAllClaims(token).getExpiration();
	}

	public void validateToken(String token) throws JwtException{
		jwtParser.parseClaimsJws(token);
	}
	
	public Long extractUserId(String token) {
	    Claims claims = jwtParser.parseClaimsJws(token)
	        .getBody();

	    return Long.parseLong(claims.get("userId").toString());
	}


//
//    public User extractUser(String token) {
//        String username = Jwts.parser().setSigningKey(SECRET_KEY)
//            .parseClaimsJws(token).getBody().getSubject();
//        // You’ll need to inject UserRepository here to fetch the user
//        return userRepository.findByUsername(username).orElseThrow();
//    }
	
	
	public String extractToken(HttpServletRequest request) {
		String header = request.getHeader("Authorization");//"Authorization" in postman--> name where the bearer token stores in headers
        
		if (header != null && header.startsWith("Bearer ")) {//begining index of token header.payload.signatur
			return header.substring(7);
		}
		return null;
	}

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
}

