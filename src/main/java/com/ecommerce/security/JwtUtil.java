package com.ecommerce.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
 

 
 @Component
 public class JwtUtil {

     private static final String SECRET =
             "mysecretkeymysecretkeymysecretkey123"; // 32+ chars

     private static final long EXPIRATION = 3600000; // 1 hour

     private Key getSigningKey() {
         return Keys.hmacShaKeyFor(SECRET.getBytes());
     }
 
 public String generateToken(String username, String role) {

     return Jwts.builder()
             .setSubject(username)
             .claim("role", role)
             .setIssuedAt(new Date())
             .setExpiration(
                     new Date(System.currentTimeMillis() + EXPIRATION)
             )
             .signWith(getSigningKey(), SignatureAlgorithm.HS256)
             .compact();
 }
 
 
 public Claims extractClaims(String token) {

     return Jwts.parserBuilder()
             .setSigningKey(getSigningKey())
             .build()
             .parseClaimsJws(token)
             .getBody();
 }
}
 
 
 
 
 
 