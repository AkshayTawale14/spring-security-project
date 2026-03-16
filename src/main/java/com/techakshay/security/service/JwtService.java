package com.techakshay.security.service;

import com.techakshay.security.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    public String secretKey;

    public String generateToken(User user) {
        // token generation implementation

        Map<String, Object> claims = new HashMap<>();
        return Jwts.builder()                   //return jwt token to userService
                .claims()
                .add(claims)
                .subject(user.getUsername())
                .issuer("ATC")
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 60 * 10 * 1000))
                .and()
                .signWith(generateKey())
                .compact();

    }

    private SecretKey generateKey() {
        byte[] decode = Decoders.BASE64.decode(getSecretKey());
        return Keys.hmacShaKeyFor(decode);

    }

    public String getSecretKey(){
        return "PpM/jm4d3E5a+bceG6gFVtkYkvnPBurPm4TdSQBIF0M=";  //
    }

    public String extractUsername(String token) {
        return extractClaims(token, Claims::getSubject);
    }

    private <T> T extractClaims(String token, Function<Claims, T> claimResolver) {

        Claims claims = extractClaims(token);
        return claimResolver.apply(claims);

    }

    private Claims extractClaims(String token) {
        return Jwts
                .parser()
                .verifyWith(generateKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    public boolean isTokenValid(String token, UserDetails userDetails) {

        final String userName = extractUsername(token);
        return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
        
    }

    private boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {

        return extractClaims(token).getExpiration();
    }


//eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJha3NoYXkiLCJpc3MiOiJBVEMiLCJpYXQiOjE3NzI5NjY2NzUsImV4cCI6MTc3Mjk2NzI3NX0.N3YN0DlzDg2OYqH6X06aPuLn6q1fQyDDwRWS5cXTPnY







}

