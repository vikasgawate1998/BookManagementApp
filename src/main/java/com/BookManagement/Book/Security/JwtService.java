package com.BookManagement.Book.Security;

import java.util.Map;
import java.util.Date;
import java.time.Instant;
import java.security.Key;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final Key key;
    private final String issuer;
    private final String audience;
    private final long accessMinutes;

    public JwtService(
            @Value("${app.jwt.secret-b64}") String secretB64,
            @Value("${app.jwt.issuer}") String issuer,
            @Value("${app.jwt.audience}") String audience,
            @Value("${app.jwt.access-minutes}") long accessMinutes) {
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretB64));
        this.issuer = issuer;
        this.audience = audience;
        this.accessMinutes = accessMinutes;
    }

    // ✅ Generate JWT for a user
    public String generate(String subject, Map<String, Object> claims) {
        Instant now = Instant.now();
        Instant exp = now.plusSeconds(accessMinutes * 60);
        return Jwts.builder()
                .setSubject(subject)             // usually username or email
                .setIssuer(issuer)               // from properties
                .setAudience(audience)           // from properties
                .addClaims(claims)               // extra info (roles, etc.)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(exp))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ Parse and validate JWT
    public Jws<Claims> parse(String token) throws JwtException {
        return Jwts.parserBuilder()
                .requireIssuer(issuer)
                .requireAudience(audience)
                .setSigningKey(key)
                .setAllowedClockSkewSeconds(60) // allow slight clock drift
                .build()
                .parseClaimsJws(token);
    }
}
