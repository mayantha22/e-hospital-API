package com.eHospital.config;

import com.eHospital.entitie.User;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secretKey;

    private SecretKey getSecretKey(){
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String genarateToken(String username){

        Date now = new Date();
        Date expire = new Date(System.currentTimeMillis() + 86400000);

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expire)
                .signWith(getSecretKey())
                .compact();

    };

    public String getUsernameFromToken(String token){

        try {
             return Jwts.parser()
                    .verifyWith(getSecretKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();


        }catch ( JwtException ex){
            return null;
        }

    }

    public Date getExpiration(String token){
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();
    }

    public boolean isTokenValid(String token , UserDetails userDetails){

        return getUsernameFromToken(token).equals(userDetails.getUsername()) && getExpiration(token).after(new Date());

    }





}
