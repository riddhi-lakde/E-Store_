package com.estore.config;

import java.security.Key;
import java.util.Date;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtProvider {

    private final Key key =
            Keys.hmacShaKeyFor(
                    JwtConstant.SECRET_KEY.getBytes());

    /**
     * Generate JWT Token
     */
    public String generateToken(Authentication authentication) {

        String username = authentication.getName();

        Date now = new Date();

        Date expiryDate =
                new Date(now.getTime()
                        + JwtConstant.JWT_EXPIRATION);

        return Jwts.builder()

                .setSubject(username)

                .setIssuedAt(now)

                .setExpiration(expiryDate)

                .signWith(key, SignatureAlgorithm.HS256)

                .compact();

    }

    /**
     * Extract Username
     */
    public String getUsernameFromToken(String token) {

        Claims claims =

                Jwts.parserBuilder()

                        .setSigningKey(key)

                        .build()

                        .parseClaimsJws(token)

                        .getBody();

        return claims.getSubject();

    }

    /**
     * Validate JWT
     */
    public boolean validateToken(String token) {

        try {

            Jwts.parserBuilder()

                    .setSigningKey(key)

                    .build()

                    .parseClaimsJws(token);

            return true;

        } catch (Exception ex) {

            return false;

        }

    }

}