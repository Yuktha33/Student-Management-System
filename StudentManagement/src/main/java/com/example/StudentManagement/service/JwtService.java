package com.example.StudentManagement.service;

import com.example.StudentManagement.model.UserPrincipal;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    public SecretKey getKey(){
        byte[] keys= Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keys);
    }
    public String generateToken(String username){
        Map<String,Object>claims=new HashMap<>();
        return Jwts.builder()
                .claims(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60*60))
                .signWith(getKey())
                .compact();
    }
    public Claims getAllClaims(String token){
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public String getUserName(String token){
        return getAllClaims(token).getSubject();
    }
    public Date getExpiration(String token){
        return getAllClaims(token).getExpiration();
    }
    public boolean isExpired(String token){
        return getExpiration(token).before(new Date());
    }
    public boolean validateToken(String token, UserPrincipal userPrincipal){
        return userPrincipal.getUsername().equals(getUserName(token)) && (!isExpired(token));
    }
}
