package com.taskmanager.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * Utility per la gestione dei JSON Web Token (JWT).
 * Include metodi per generare, estrarre informazioni e validare token JWT.
 */
@Component
public class JwtUtils {

    // Chiave segreta lunga per firmare i token JWT (256 bit)
    private static final String JWT_SECRET = "s3greta_lunghissima_chiave_jwt_per_firmare_token_256bit";

    // Durata di validità del token in millisecondi (1 giorno)
    private static final long EXPIRATION_TIME = 86400000; // 24h

    // Chiave generata a partire dalla stringa segreta per la firma HMAC SHA-256
    private final Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes());

    /**
     * Genera un token JWT contenente il nome utente come subject.
     * Il token è firmato e ha una scadenza di 1 giorno.
     *
     * @param username nome utente da inserire nel token
     * @return token JWT compattato come stringa
     */
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) // inserisce il nome utente come subject
                .setIssuedAt(new Date()) // data di emissione
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // scadenza
                .signWith(key, SignatureAlgorithm.HS256) // firma con chiave e algoritmo HS256
                .compact();
    }

    /**
     * Estrae il nome utente (subject) da un token JWT valido.
     *
     * @param token token JWT da cui estrarre il subject
     * @return nome utente estratto dal token
     */
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key) // imposta la chiave per la verifica
                .build()
                .parseClaimsJws(token) // effettua il parsing e la verifica
                .getBody()
                .getSubject(); // estrae il subject (username)
    }

    /**
     * Valida un token JWT controllandone firma e scadenza.
     *
     * @param token token JWT da validare
     * @return true se il token è valido, false altrimenti
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(key) // imposta la chiave per la verifica
                    .build()
                    .parseClaimsJws(token); // verifica firma e scadenza
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            // Token non valido, scaduto, firma errata o formato sbagliato
            return false;
        }
    }
}
