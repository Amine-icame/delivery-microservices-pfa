package com.example.gateway_service.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

    // Clé Base64 partagée par gateway-service et identity-service, fournie par JWT_SECRET.
    private final Key signKey;

    public JwtUtil(@Value("${jwt.secret}") String secret) {
        this.signKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    public void validateToken(final String token) {
        Jwts.parserBuilder().setSigningKey(signKey).build().parseClaimsJws(token);
    }
}