//package com.VILT.saraswathi.util;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import java.nio.charset.StandardCharsets;
//import java.util.List;
//
//@Component
//public class JwtUtil {
//
//    @Value("${security.jwt.secret:demo-secret-change-me-please-32-bytes-minimum}")
//    private String secret;
//
//    private Claims parse(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//
//    public boolean isValid(String token) {
//        try { parse(token); return true; } catch (Exception e) { return false; }
//    }
//
//    public String getSubject(String token) {
//        return parse(token).getSubject();
//    }
//
//    @SuppressWarnings("unchecked")
//    public List<String> getRoles(String token) {
//        Object r = parse(token).get("role");
//        if (r instanceof String s) return List.of(s);
//        if (r instanceof List<?> l) return (List<String>) l;
//        return List.of();
//    }
//}
package com.vilt.saraswati.util;


