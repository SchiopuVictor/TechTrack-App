package com.techtrack.services;

import com.techtrack.entity.Functie;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import javax.crypto.SecretKey;
import java.util.Date;

public class Jwt {
    private final SecretKey secretKey;
    private final Claims claims;
    public Jwt(SecretKey secretKey, Claims claims) {
        this.secretKey = secretKey;
        this.claims = claims;
    }

    public boolean isExpired() {
        return claims.getExpiration().before(new Date());
    }

    public Long getAngajatId(String token) {
        return Long.valueOf(claims.getSubject());
    }

    public Functie getAgajatFunctie(String token) {
        return Functie.valueOf(claims.get("functie", String.class));
    }

    public String toString(){
        return Jwts.builder().claims(claims).signWith(secretKey).compact();
    }
}
