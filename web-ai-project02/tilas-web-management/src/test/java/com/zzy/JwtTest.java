package com.zzy;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
import org.junit.jupiter.api.Test;

public class JwtTest {

  @Test
  public void testGenerateJwt() {
    Map<String, Object> dataMap = new HashMap<>();
    dataMap.put("id", 1);
    dataMap.put("username", "zzy");

    // 1. Method 1: Generate a proper SecretKey object from your string (0.12.x is strict about this)
    //    String secretString = "zzythisismykeyisitlongenoughforthirtytwomaybe";
    //    SecretKey secretKey = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));

    // 1. Method 2: Base64
    // Secure Base64 string (decodes to a 32-byte / 256-bit secure key)
    String secretString = "enp5dGhpc2lzbXlrZXlpc2l0bG9uZ2Vub3VnaGZvcnRoaXJ0eXR3b21heWJl";

    // CORRECT: Decodes the Base64 back into its original raw bytes
    byte[] keyBytes = Decoders.BASE64.decode(secretString);
    SecretKey secretKey = Keys.hmacShaKeyFor(keyBytes);

    // 2. Build the token using the new API
    String jwt = Jwts.builder()
        .claims(dataMap) // <-- Alternative to addClaims()
        .expiration(new Date(System.currentTimeMillis() + 1800 * 1000)) // <-- Updated method name
        .signWith(secretKey, Jwts.SIG.HS256) // <-- Passing the Key and new SIG enum directly
        .compact();

    System.out.println(jwt);
  }

  @Test
  public void testParseJwt() {
    // 1. You MUST use the exact same secure SecretKey object used during generation
    String secretString = "enp5dGhpc2lzbXlrZXlpc2l0bG9uZ2Vub3VnaGZvcnRoaXJ0eXR3b21heWJl";
    byte[] keyBytes = Decoders.BASE64.decode(secretString);
    SecretKey secretKey = Keys.hmacShaKeyFor(keyBytes);

    // Your JWT token string generated from the new code
    String jwtToken = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJ6enkiLCJleHAiOjE3ODI1NDQ4MDl9.g8rL3u6hrIFyGYyAmv1lMfXv0bZjOuUJDntDXJ1Hjzw";

    // 2. Parse the token using the new builder syntax
    Claims claims = Jwts.parser()
        .verifyWith(secretKey)    // <-- Replaces setSigningKey()
        .build()                  // <-- Creates the immutable parser object
        .parseSignedClaims(jwtToken) // <-- Replaces parseClaimsJws()
        .getPayload();            // <-- Replaces getBody()

    // 3. Print your custom claims
    System.out.println(claims);
  }
}
