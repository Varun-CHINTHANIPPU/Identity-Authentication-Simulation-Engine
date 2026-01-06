package com.authsim;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== AuthFlow Simulator started successfully ===");
        logger.info("Running on Java version: {}", System.getProperty("java.version"));

        User admin = new User("alice", "secret123", "ADMIN");
        User regularUser = new User("bob", "password", "USER");

        TokenService tokenService = new TokenService();

        logger.info("TEST 1: Generating and validating a fresh token for admin...");

        String adminToken = tokenService.generateToken(admin);

        boolean result = tokenService.validateToken(adminToken);

        System.out.println("\nValidation result for fresh token: " + result);

        if (result) {
            System.out.println("✅ Validation successful — token is good!");
        } else {
            System.out.println("❌ Validation failed — something's wrong");
        }

        System.out.println("\nNext, we'll break the token on purpose to see failure logs!");
        logger.info("TEST 2: Simulating an EXPIRED token...");
        SecretKey tempKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

        Instant now = Instant.now();
        Instant shortExpiry = now.plus(2, ChronoUnit.SECONDS);

        String shortToken = Jwts.builder()
                .subject(admin.username())
                .claim("role", admin.role())
                .issuedAt(Date.from(now))
                .expiration(Date.from(shortExpiry))
                .signWith(tempKey)
                .compact();

        System.out.println("\nShort-lived token generated. Waiting 3 seconds for expiry...");
        try {
            Thread.sleep(3000);  // Wait 3 seconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        boolean expiredValid = tokenService.validateToken(shortToken);

        System.out.println("\nValidation result for EXPIRED token: " + expiredValid);
        if (expiredValid) {
            System.out.println("✅ Still valid (should not happen!)");
        } else {
            System.out.println("✅ Correctly rejected — token expired!");
        }
    }
}
