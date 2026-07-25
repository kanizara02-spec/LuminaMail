package com.Minimail.backend.jwt;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Component;


import javax.crypto.SecretKey;

import java.util.Date;



@Component
public class JwtUtil {



    private final String SECRET =
            "MiniMailSuperSecretKeyForJWTAuthentication2026SecureKey";



    private final long TOKEN_VALIDITY =
            1000 * 60 * 60 * 10;



    private final SecretKey key =
            Keys.hmacShaKeyFor(
                    SECRET.getBytes()
            );




    // ===============================
    // Generate JWT Token
    // ===============================

    public String generateToken(String email) {


        return Jwts.builder()

                .setSubject(email)

                .claim(
                        "role",
                        "USER"
                )

                .setIssuedAt(
                        new Date()
                )

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + TOKEN_VALIDITY
                        )
                )

                .signWith(
                        key,
                        SignatureAlgorithm.HS256
                )

                .compact();

    }





    // ===============================
    // Extract Email
    // ===============================

    public String extractEmail(String token) {


        return extractClaims(token)
                .getSubject();

    }





    // ===============================
    // Extract Claims
    // ===============================

    public Claims extractClaims(String token) {


        return Jwts.parserBuilder()

                .setSigningKey(key)

                .build()

                .parseClaimsJws(token)

                .getBody();

    }





    // ===============================
    // Validate Token
    // ===============================

    public boolean validateToken(String token) {


        try {


            Claims claims =
                    extractClaims(token);



            Date expiration =
                    claims.getExpiration();



            return expiration.after(
                    new Date()
            );


        }

        catch(Exception e) {


            return false;

        }

    }





    // ===============================
    // Token Expiry Check
    // ===============================

    public boolean isTokenExpired(String token) {


        try {


            return extractClaims(token)
                    .getExpiration()
                    .before(
                            new Date()
                    );


        }

        catch(Exception e) {


            return true;

        }

    }




    // ===============================
    // Token Refresh Ready
    // ===============================

    public String refreshToken(String email) {


        return generateToken(email);

    }



}