package org.example.springloginregistroactivmb.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Service
public class JwtService {
    private final Key key;

    public JwtService(@Qualifier("JWT") Key key) {
        this.key = key;
    }

    public String generateToken(String nombre) {
        String jwt = Jwts.builder()
                .setSubject("Servidor")
                .setIssuer("Servidor")
                .setExpiration(Date
                        .from(LocalDateTime.now().plusSeconds(60).atZone(ZoneId.systemDefault())
                                .toInstant()))
                .claim("user", nombre)
                .signWith(key).compact();

        return jwt;
    }

    public String validateToken(String token) {
        Jws<Claims> jws = Jwts.parserBuilder()
                .setSigningKey(key)
                .build().parseClaimsJws(token);
        return (String) jws.getBody().get("user");
    }
}
