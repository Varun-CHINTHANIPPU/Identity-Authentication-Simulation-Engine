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

public class TokenService {
    private static final Logger logger = LoggerFactory.getLogger(TokenService.class);

    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    private static final long EXPIRATION_MINUTES =  15;

    public String generateToken(User user){
        Instant now = Instant.now();
        Instant expiry = now.plus(EXPIRATION_MINUTES, ChronoUnit.MINUTES);

        String token = Jwts.builder()
                .subject(user.username())
                .claim("role",user.role())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry))
                .signWith(SECRET_KEY)
                .compact();
        logger.info("Generated JWT for user '{}' with role '{}'. Expires in {} minutes.",
                user.username(), user.role(), EXPIRATION_MINUTES);
        logger.debug("Raw token: {}", token);

        return token;
    }

    public boolean validateToken(String token){
        try{
            Jwts.parser()
                    .verifyWith(SECRET_KEY)
                    .build()
                    .parseSignedClaims(token);
            logger.info("token validated successfully");
            return true;
        }
        catch(Exception e){
            logger.error("Token Validation failed: {}",e.getMessage());
            return false;
        }
    }
}
