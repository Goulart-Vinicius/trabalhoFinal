package com.backend.trabalhofinal.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

/**
 * Serviço de geração e validação de tokens JWT.
 * Referência: Tópico 17 - Segurança em APIs (Autenticação Stateless com JWT).
 */
@Service
public class JwtTokenService {

    private final SecretKey key;
    @Getter
    private final long expirationMs;
    private final String issuer;
    private final Duration ttl;

    public JwtTokenService(
        @Value("${api.security.jwt.secret}") String secret,
        @Value("${api.security.jwt.issuer}") String issuer,
        @Value("${api.security.jwt.ttl}") Duration ttl

    ) {
        // Garantir chave de pelo menos 256 bits para HMAC-SHA256
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        this.key = Keys.hmacShaKeyFor(keyBytes);
        this.expirationMs = ttl.toMillis();
        this.issuer = issuer;
        this.ttl = ttl;
    }


    public String generateToken(Long id, String email, String role) {
        Instant now = Instant.now();
        Date expiryDate = Date.from(now.plus(ttl));

        String roleWithPrefix = role.startsWith("ROLE_") ? role : "ROLE_" + role;

        return Jwts.builder()
                .subject(email)
                .issuer(issuer)
                .claim("id", id)
                .claim("role", roleWithPrefix)
                .issuedAt(Date.from(now))
                .expiration(expiryDate)
                .signWith(key)
                .id(UUID.randomUUID().toString())
                .compact();
    }

    public Claims parse(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .requireIssuer(issuer)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .requireIssuer(issuer)
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String getEmailFromToken(String token) {
        Claims claims = this.parse(token);
        return claims.getSubject();
    }

    public String getRoleFromToken(String token) {
        Claims claims = this.parse(token);
        return claims.get("role", String.class);
    }

    public Long getIdFromToken(String token) {
        Claims claims = this.parse(token);

        Number id = claims.get("id", Number.class);
        return id != null ? id.longValue() : null;
    }

}
