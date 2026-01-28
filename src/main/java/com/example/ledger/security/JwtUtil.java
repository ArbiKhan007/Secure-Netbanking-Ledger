package com.example.ledger.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.List;

@Component
public class JwtUtil {
    private final SecretKey secretKey;

    public JwtUtil(@Value("${secret}") String secret){
        this.secretKey=Keys.hmacShaKeyFor(secret.getBytes());
    }

    //claim extraction
    public String extractUserId(String token){
        return parseClaims(token).getSubject();
    }

    public List<String> extractRoles(String token){
        return parseClaims(token).get("roles", List.class);
    }

    //token validation
    public boolean isValidToken(String token){
        try{
            parseClaims(token);
            return true;
        }catch (JwtException | IllegalArgumentException e){
            return false;
        }
    }

    //internal
    private Claims parseClaims(String token){
        return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();
    }
}
