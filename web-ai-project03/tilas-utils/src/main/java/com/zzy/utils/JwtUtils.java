package com.zzy.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.util.Map;
import javax.crypto.SecretKey;

public class JwtUtils {

    // 1. Identical Base64 secret key from your test class
    private static final String SECRET_STRING = "enp5dGhpc2lzbXlrZXlpc2l0bG9uZ2Vub3VnaGZvcnRoaXJ0eXR3b21heWJl";
    
    // Token expiration time configuration (12 hours in milliseconds)
    private static final long EXPIRATION_TIME_MS = 12 * 3600 * 1000L; 

    // Reusable, thread-safe SecretKey compiled once when class loads
    private static final SecretKey SECRET_KEY;

    static {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_STRING);
        SECRET_KEY = Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Generate a JWT token containing custom claims.
     * * @param claims Map of custom data payload elements to embed in the token.
     * @return Compacted String JWT representation.
     */
    public static String generateJwt(Map<String, Object> claims) {
        return Jwts.builder()
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME_MS))
                .signWith(SECRET_KEY, Jwts.SIG.HS256)
                .compact();
    }

    /**
     * Parse and validate a signed JWT token, returning its payload claims.
     * * @param jwtToken The raw JWT string.
     * @return Claims payload if valid.
     * @throws io.jsonwebtoken.JwtException if the token is expired, tampered with, or invalid.
     */
    public static Claims parseJwt(String jwtToken) {
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(jwtToken)
                .getPayload();
    }
}