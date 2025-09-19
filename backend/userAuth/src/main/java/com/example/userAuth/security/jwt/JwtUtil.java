package com.example.userAuth.security.jwt;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
@Component
public class JwtUtil {
	 private final String SECRET = "thisIsASecretKeyThatIsAtLeast32CharsLong";
	    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	    private final long EXPIRATION = 1000 * 60 * 60; // 1 hour

	 
	    public String generateToken(String email, String role, Long userId) {
	        return Jwts.builder()
	                .setSubject(email)  
	                .claim("role", role)
	                .claim("userId", userId)
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
	                .signWith(key, SignatureAlgorithm.HS256)
	                .compact();
	    }

	   
	    public Claims getClaims(String token) {
	        return Jwts.parserBuilder().setSigningKey(key).build()
	                .parseClaimsJws(token).getBody();
	    }


	    public boolean isTokenValid(String token, String email) {
	        try {
	            final String subject = getClaims(token).getSubject();
	            final Date exp = getClaims(token).getExpiration();
	            return subject.equals(email) && exp.after(new Date());
	        } catch (JwtException | IllegalArgumentException e) {
	            return false;
	        }
	    }

	    public String extractEmail(String token) { return getClaims(token).getSubject(); }
	    public String extractRole(String token) { return getClaims(token).get("role", String.class); }
	    public Long extractUserId(String token) { return getClaims(token).get("userId", Long.class); }
	}
