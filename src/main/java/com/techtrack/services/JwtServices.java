package com.techtrack.services;

import com.techtrack.config.JwtConfig;
import com.techtrack.entity.Angajat;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@AllArgsConstructor
public class JwtServices {
    private final JwtConfig jwtConfig;

    public Jwt generateAccessToken(Angajat angajatId) {
        return generateToken(angajatId, jwtConfig.getExpirationAccessTokenTime());
    }
    public Jwt generateRefreshToken(Angajat angajatId) {
        return generateToken(angajatId, jwtConfig.getExpirationRefreshTokenTime());
    }

    private Jwt generateToken(Angajat angajat, long tokenExpiration) {

        Claims claims = Jwts.claims()
                .subject(angajat.getId().toString())
                .add("nume",angajat.getNume())
                .add("email",angajat.getEmail())
                .add("functie",angajat.getFunctie())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+1000*tokenExpiration)).build();
        return new Jwt(jwtConfig.getSecretKey(),claims);
    }

    public Jwt parseToken(String token){
        try {
            Claims claims = getClaims(token);
            return new Jwt(jwtConfig.getSecretKey(),claims);
        }catch (JwtException e){
            return null;
        }

    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                 .verifyWith(jwtConfig.getSecretKey())
                 .build()
                 .parseSignedClaims(token)
                 .getPayload();
    }



}
