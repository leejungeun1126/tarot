package com.jungeun.tarotbackend.security.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Component
@Log4j2
public class JwtProviderImpl implements JwtProvider {
  @Value("${app.jwt.secret}")
  private String JWT_SECRET;

  @Override
  public String create(String username) {
    Date expiredData = Date.from(Instant.now().plus(1, ChronoUnit.HOURS));
    Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes(StandardCharsets.UTF_8));

    return Jwts.builder()
        .signWith(key, SignatureAlgorithm.HS512)
        .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(expiredData)
        .compact();
  }

  public String validate(String jwt) {
    String subject = null;
    Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes(StandardCharsets.UTF_8));
    try {
      subject = Jwts.parserBuilder()
          .setSigningKey(key)
          .build()
          .parseClaimsJws(jwt)
          .getBody()
          .getSubject();

    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
    return subject;
  }
}