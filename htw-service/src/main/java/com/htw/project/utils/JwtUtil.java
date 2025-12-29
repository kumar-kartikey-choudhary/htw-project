package com.htw.project.utils;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
@Slf4j
public class JwtUtil {


//    private final String SECRET_KEY = "BrickWorksProSecretKeyForJWTGenerationWhichIsSecureAndLongEnough";
//
//    // --- NEW METHOD to generate a proper Key object ---
//    private Key getSigningKey() {
//        byte[] keyBytes = this.SECRET_KEY.getBytes(StandardCharsets.UTF_8);
//        return Keys.hmacShaKeyFor(keyBytes);
//    }
//
//    // Extracts the username from a given token
//    public String extractUsername(String token) {
//        return extractClaim(token, Claims::getSubject);
//    }
//
//    // Extracts the expiration date from a given token
//    public Date extractExpiration(String token) {
//        return extractClaim(token, Claims::getExpiration);
//    }
//
//    // A generic function to extract a specific claim (piece of information) from the token
//    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//        final Claims claims = extractAllClaims(token);
//        return claimsResolver.apply(claims);
//    }
//    private Claims extractAllClaims(String token) {
//        // return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
//        // --- UPDATED to use the Key object ---
//        return Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody();
//    }
//
//
//    // Checks if the token has expired
//    private Boolean isTokenExpired(String token) {
//        return extractExpiration(token).before(new Date());
//    }
//
//    // Generates a new JWT for a given UserDetails object
//    public String generateToken(UserDetails userDetails) {
//        Map<String, Object> claims = new HashMap<>();
//        return createToken(claims, userDetails.getUsername());
//    }
//
//    private String createToken(Map<String, Object> claims, String subject) {
//        return Jwts.builder()
//                .setClaims(claims)
//                .setSubject(subject) // The subject is the username
//                .setIssuedAt(new Date(System.currentTimeMillis())) // Token creation time
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // Token valid for 10 hours
//                // .signWith(SignatureAlgorithm.HS256, SECRET_KEY) // Sign the token with our secret key
//                // .compact();
//                // --- UPDATED to use the Key object and specify the algorithm ---
//                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    // Validates the token by checking if the username matches and if it has not expired
//    public Boolean validateToken(String token, UserDetails userDetails) {
//        final String username = extractUsername(token);
//        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
//    }
}
