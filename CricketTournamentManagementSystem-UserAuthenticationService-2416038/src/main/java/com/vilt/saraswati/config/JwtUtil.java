package com.vilt.saraswati.config;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.vilt.saraswati.dto.LoginDto;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class JwtUtil {

    private final static String KEY = "mysuperlong_secretkey_for_jwt2416038";
    private static final SecretKey SECRET_KEY = Keys
			.hmacShaKeyFor(KEY.getBytes(StandardCharsets.UTF_8));

  //private final long EXPIRATION_TIME = 1000*60*60;//(1hr)
    
    public String generateToken(Authentication authentication) {

		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		List<String> roles = userDetails
				.getAuthorities().stream()
				.map(GrantedAuthority::getAuthority) // Extract																						// "ROLE_ADMIN"
				.toList();
		return Jwts.builder()
				.setSubject(userDetails.getUsername())
				.claim("role", roles).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
				.signWith(SECRET_KEY, SignatureAlgorithm.HS256) // secure signing
				.compact();
	}

    
    private Claims extractAllClaims(String token) {
    	// your key here (should be a Key, not raw string for best practice)->hmacShakey
	    return Jwts.parserBuilder()
	               .setSigningKey(SECRET_KEY)   // set the key used to verify the token
	               .build()
	               .parseClaimsJws(token)       // parse and validate the JWT
	               .getBody();                  // extract the payload (claims)

	}

	public Boolean isTokenExpired(String token) {
		return extractAllClaims(token).getExpiration().before(new Date());
	}

	
	public Date extractExpiration(String token)
	{
		return extractAllClaims(token).getExpiration();
	}

    public boolean validateToken(String token) {
//        try {
//            Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
//            return true;
//        } catch (JwtException e) {
//            return false;
//        }
        return !isTokenExpired(token);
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

