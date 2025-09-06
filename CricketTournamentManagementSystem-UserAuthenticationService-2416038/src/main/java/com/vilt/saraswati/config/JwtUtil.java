//package com.vilt.saraswati.config;
//
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//
//import javax.crypto.SecretKey;
//
//import org.springframework.stereotype.Component;
//
//import com.vilt.saraswati.dto.LoginDto;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import jakarta.servlet.http.HttpServletRequest;
//
//@Component
//public class JwtUtil {
//
//    private final static String KEY = "your_secret_key";
//    private static final SecretKey SECRET_KEY = Keys
//			.hmacShaKeyFor(KEY.getBytes(StandardCharsets.UTF_8));
//
//  //private final long EXPIRATION_TIME = 1000*60*60;//(1hr)
//    
//    public String generateToken(LoginDto user) {
//        return Jwts.builder()
//                .setSubject(user.getUsername())
//                // .claim("role", user.getRole().name())
//                .setIssuedAt(new Date())
//                .setExpiration((new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))) //10hr
//                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
//                .compact();
//    }
//    
//    
//    private Claims extractAllClaims(String token) {
//    	// your key here (should be a Key, not raw string for best practice)->hmacShakey
//	    return Jwts.parserBuilder()
//	               .setSigningKey(SECRET_KEY)   // set the key used to verify the token
//	               .build()
//	               .parseClaimsJws(token)       // parse and validate the JWT
//	               .getBody();                  // extract the payload (claims)
//
//	}
//
//	public Boolean isTokenExpired(String token) {
//		return extractAllClaims(token).getExpiration().before(new Date());
//	}
//
//
//    public boolean validateToken(String token) {
////        try {
////            Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
////            return true;
////        } catch (JwtException e) {
////            return false;
////        }
//        return !isTokenExpired(token);
//    }
////
////    public User extractUser(String token) {
////        String username = Jwts.parser().setSigningKey(SECRET_KEY)
////            .parseClaimsJws(token).getBody().getSubject();
////        // You’ll need to inject UserRepository here to fetch the user
////        return userRepository.findByUsername(username).orElseThrow();
////    }
//	
//	
//	public String extractToken(HttpServletRequest request) {
//		String header = request.getHeader("Authorization");//"Authorization" in postman--> name where the bearer token stores in headers
//        
//		if (header != null && header.startsWith("Bearer ")) {//begining index of token header.payload.signatur
//			return header.substring(7);
//		}
//		return null;
//	}
//
//    public String extractUsername(String token) {
//        return extractAllClaims(token).getSubject();
//    }
//}
//
