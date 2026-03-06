package com.cdac.spring.util;

import java.security.SignatureException;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtility {
	private final String SECRET="a-string-secret-at-least-256-bits-long";
	private final SecretKey key=Keys.hmacShaKeyFor(SECRET.getBytes());

	public String generateToken(String username) {
		return Jwts.builder()
				.subject(username)
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith(key,Jwts.SIG.HS256)
				.compact();
	}
	
	public Claims decodeToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } 
        catch (ExpiredJwtException e) {
            // Return claims even if expired
            return e.getClaims();
        }
    }
	
	public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);
            return true; // Valid token
        } 
        catch (ExpiredJwtException e) {
            System.err.println("Token expired: " + e.getMessage());
        } 
//        catch (SignatureException e) {
//            System.err.println("Invalid signature: " + e.getMessage());
//        }
        catch (MalformedJwtException e) {
            System.err.println("Malformed token: " + e.getMessage());
        } 
        catch (UnsupportedJwtException e) {
            System.err.println("Unsupported token: " + e.getMessage());
        } 
        catch (IllegalArgumentException e) {
            System.err.println("Empty or null token: " + e.getMessage());
        }
        
        return false; // Invalid token
    }

	public String extractUsername(String token) {
		return decodeToken(token).getSubject();
	}
}
