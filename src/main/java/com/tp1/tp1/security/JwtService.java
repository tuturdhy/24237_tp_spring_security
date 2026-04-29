package com.tp1.tp1.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET = "ma-cle-secrete-super-longue-12345678";
    private static final long EXPIRATION = 1000 * 60 * 60 * 10; // 10 heures

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // Générer un token
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)           // ← nouveau dans 0.12.x
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getKey())
                .compact();
    }

    // Extraire le username
    public String extractUsername(String token) {
        return Jwts.parser()                 // ← remplace parserBuilder()
                .verifyWith(getKey())        // ← remplace setSigningKey()
                .build()
                .parseSignedClaims(token)    // ← remplace parseClaimsJws()
                .getPayload()
                .getSubject();
    }

    // Vérifier si le token est valide
    public boolean isTokenValid(String token) {
        try {
            extractUsername(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}