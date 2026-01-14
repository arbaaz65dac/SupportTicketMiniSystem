package com.anka.SupportTicketApplication.config;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    
    private static final String SECRET_KEY =
            "support-ticket-secret-key-very-secure-123";

    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    
    public String generateToken(Long userId, String role) {

        return Jwts.builder()
                .setSubject(userId.toString())
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60)
                ) // 1 hour
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    
    public Long extractUserId(String token) {
        return Long.parseLong(extractAllClaims(token).getSubject());
    }

    
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }
}
