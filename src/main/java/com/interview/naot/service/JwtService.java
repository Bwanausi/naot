package com.interview.naot.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;

@Service

public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    private SecretKey getKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(UserDetails ud){
        return Jwts
                .builder()
                .claims()
                .add("ROLE",ud.getAuthorities())
                .subject(ud.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60*60*30))
                .and()
                .signWith(getKey())
                .compact();
    }

    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject);
    }

    private <T> T extractClaim(String token, Function<Claims,T> resolver){
        final Claims claim=getAllClaims(token);
        return resolver.apply(claim);
    }
    private Claims getAllClaims(String token){
        return Jwts
                .parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

  public boolean isTokenValid(String token,UserDetails userDetails){
        final String userName=extractUsername(token);
        return userName.equals(userDetails.getUsername())&&!isTokenExpire(token);
  }

  private boolean isTokenExpire(String token){
        return extractExpiration(token).before(new Date());
  }

  private Date extractExpiration(String token){
        return extractClaim(token,Claims::getExpiration);
  }

}
