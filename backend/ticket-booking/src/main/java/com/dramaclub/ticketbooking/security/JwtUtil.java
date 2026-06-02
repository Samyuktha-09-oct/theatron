package com.dramaclub.ticketbooking.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    
    @Value("${jwt.secret:YourSecretKeyForJWTTokenGenerationAndValidationPurpose123456789}")
    private String secret;
    
    @Value("${jwt.expiration:86400000}")
    private long expiration; // Default 24 hours
    
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    
    public String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    
    public String extractEmail(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    
    public String extractRole(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            String role = claims.get("role", String.class);
            
            if (role == null || role.isEmpty()) {
                System.out.println("⚠️ Role claim is null or empty in token, using default 'USER'");
                return "USER"; // Default role
            }
            return role;
        } catch (Exception e) {
            System.out.println("❌ Error extracting role: " + e.getMessage());
            return "USER"; // Return default role instead of null
        }
    }
    
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            System.out.println("✅ Token validation successful");
            return true;
        } catch (io.jsonwebtoken.ExpiredJwtException e) {
            System.out.println("❌ Token expired: " + e.getMessage());
            return false;
        } catch (io.jsonwebtoken.MalformedJwtException e) {
            System.out.println("❌ Malformed token: " + e.getMessage());
            return false;
        } catch (io.jsonwebtoken.SignatureException e) {
            System.out.println("❌ Invalid token signature: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("❌ Token validation error: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            return false;
        }
    }
}
