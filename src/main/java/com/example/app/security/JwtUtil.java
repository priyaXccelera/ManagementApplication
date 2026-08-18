package com.example.app.security;

import com.example.app.entity.AppUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    private final String secret;
    private final long expirationMinutes;
    public JwtUtil(@Value("${app.jwt.secret:default-development-secret-key-for-hs256-signing-change-me}") String secret,
                   @Value("${app.jwt.expiration-minutes:30}") long expirationMinutes) {
        this.secret = (secret == null || secret.length() < 32) ? "default-development-secret-key-for-hs256-signing-change-me" : secret;
        this.expirationMinutes = expirationMinutes;
    }
    private SecretKey key() {
        byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
        if (bytes.length < 32) bytes = "default-development-secret-key-for-hs256-signing-change-me".getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(bytes);
    }
    public String generateToken(AppUser user) {
        Instant now = Instant.now();
        return Jwts.builder().subject(user.getEmail()).claim("uid", user.getId()).claim("role", user.getRole().name())
                .issuedAt(Date.from(now)).expiration(Date.from(now.plusSeconds(expirationMinutes * 60))).signWith(key()).compact();
    }
    public String extractEmail(String token) { return claims(token).getSubject(); }
    public boolean isValid(String token) { try { return claims(token).getExpiration().after(new Date()); } catch (Exception ex) { return false; } }
    public long getExpirationSeconds() { return expirationMinutes * 60; }
    private Claims claims(String token) { return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload(); }
    public String resolveToken(String authorizationHeader) { if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) return authorizationHeader.substring(7); return null; }
}
