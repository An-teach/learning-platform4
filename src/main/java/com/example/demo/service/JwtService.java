package com.example.demo.service;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.util.KeyUtil;
import com.nimbusds.jwt.JWTClaimsSet;

@Service
public class JwtService {

    private final String secretKey = KeyUtil.generateSecret(32);

    public String generateToken(String username, String role, User user) {
        try {
            Date expiration = new Date(System.currentTimeMillis() + 3600000);

            JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(username)
                .issuer("https://learning-platform.com")
                .claim("role", role)
                .claim("userId", user.getId())
                .expirationTime(expiration)
                .build();

            return KeyUtil.signWithSecret(claimsSet, secretKey).serialize();
        } catch (Exception e) {
            throw new RuntimeException("JWT 簽發失敗", e);
        }
    }

    public boolean validateToken(String token) {
        return KeyUtil.verifyJWTSignature(token, secretKey);
    }

    public String extractUsername(String token) {
        try {
            return KeyUtil.getClaimsFromToken(token).getSubject();
        } catch (Exception e) {
            return null;
        }
    }

    public String extractRole(String token) {
        try {
            return KeyUtil.getClaimsFromToken(token).getStringClaim("role");
        } catch (Exception e) {
            return null;
        }
    }
}