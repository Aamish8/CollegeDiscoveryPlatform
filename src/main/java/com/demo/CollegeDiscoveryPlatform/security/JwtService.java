package com.demo.CollegeDiscoveryPlatform.security;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
@Component
public class JwtService {
	private final String SECRET = "mySecretKeymySecretKeymySecretKeymySecretKey";

 public String generateToken(String email) {
	 return Jwts.builder()
			 .subject(email)
			 .issuedAt(new Date())
			 .expiration(new Date(System.currentTimeMillis()+86400000))
			 .signWith(getKey())
			 .compact();
 }
 public SecretKey getKey() {
     return Keys.hmacShaKeyFor(
             SECRET.getBytes(StandardCharsets.UTF_8)
     );
 }
 public String extractEmail(String token) {
	 return Jwts.parser()
			 .verifyWith(getKey())
			 .build()
			 .parseSignedClaims(token)
			 .getPayload()
			 .getSubject();
 }
}
