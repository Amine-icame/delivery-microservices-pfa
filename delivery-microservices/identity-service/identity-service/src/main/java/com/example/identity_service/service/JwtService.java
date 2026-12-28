package com.example.identity_service.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    // Clé Base64 partagée par gateway-service et identity-service, fournie par JWT_SECRET.
    private final Key signKey;

    public JwtService(@Value("${jwt.secret}") String secret) {
        this.signKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    public void validateToken(final String token) {
        Jwts.parserBuilder().setSigningKey(signKey).build().parseClaimsJws(token);
    }

    public String generateToken(String userName, Map<String, Object> claims) {
        return createToken(claims, userName);
    }

    private String createToken(Map<String, Object> claims, String userName) {
        return Jwts.builder()
                .setClaims(claims)
                .setClaims(claims)
                .setSubject(userName)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30)) // Expire dans 30 minutes
                .signWith(signKey, SignatureAlgorithm.HS256).compact();
    }
}