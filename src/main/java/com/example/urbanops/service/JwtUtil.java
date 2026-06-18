package com.example.urbanops.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration-ms}")
    private long expirationMs;

    public String generateToken(String username) {
        Algorithm alg = Algorithm.HMAC256(secret.getBytes());
        return JWT.create()
                .withSubject(username)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + expirationMs))
                .sign(alg);
    }

    public String validateTokenAndGetUsername(String token) {
        Algorithm alg = Algorithm.HMAC256(secret.getBytes());
        DecodedJWT jwt = JWT.require(alg).build().verify(token);
        return jwt.getSubject();
    }
}