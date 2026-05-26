package com.leolenindev.taskmanagerapi.service;

import com.leolenindev.taskmanagerapi.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    // método que gera o token recebendo o usuário
    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getEmail())                                       // quem é o usuário — normalmente o email
                .issuedAt(new Date(System.currentTimeMillis()))                 // quando o token foi gerado
                .expiration(new Date(System.currentTimeMillis() + expiration))  // quando o token expira
                .signWith(getSigningKey())                                      // assina com a chave secreta
                .compact();                                                     // gera a string final
    }

    // método que extrai o email do token
    public String extractEmail(String token) {
        return extractClaims(token).getSubject(); // pega o subject — que você definiu como email
    }

    // método que valida se o token é válido
    public boolean isTokenValid(String token, User user) {
        if (!extractEmail(token).equals(user.getEmail()))
            return false;

        if (extractClaims(token).getExpiration().before(new Date(System.currentTimeMillis())))
            return false;

        return true;
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())  // a mesma chave secreta usada pra assinar
                .build()
                .parseSignedClaims(token)     // lê e valida o token
                .getPayload();                // pega o payload (claims)
    }

}
