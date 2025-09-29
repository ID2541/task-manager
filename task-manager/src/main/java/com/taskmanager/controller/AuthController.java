package com.taskmanager.controller;

import com.taskmanager.dto.LoginRequest;
import com.taskmanager.dto.RegisterRequest;
import com.taskmanager.security.JwtUtils;
import com.taskmanager.security.CustomUserDetails;
import com.taskmanager.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsabile della gestione dell'autenticazione e registrazione degli utenti.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final AuthService authService;

    /**
     * Costruttore del controller con injection delle dipendenze necessarie.
     *
     * @param authenticationManager gestisce l'autenticazione utente
     * @param jwtUtils              utilità per generare e validare i token JWT
     * @param authService           servizio per la registrazione degli utenti
     */
    @Autowired
    public AuthController(AuthenticationManager authenticationManager,
                          JwtUtils jwtUtils,
                          AuthService authService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.authService = authService;
    }

    /**
     * Endpoint per l'autenticazione dell'utente.
     *
     * @param loginRequest credenziali dell'utente (username e password)
     * @return token JWT e informazioni base dell'utente autenticato
     */
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        // Autentica l'utente con username e password
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword())
        );

        // Imposta il contesto di sicurezza con l'utente autenticato
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Genera un token JWT per l'utente autenticato
        String jwt = jwtUtils.generateToken(authentication.getName());

        // Recupera i dettagli personalizzati dell'utente autenticato
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        // Restituisce il token JWT, username e ruolo
        return ResponseEntity.ok(
                new JwtResponse(jwt, userDetails.getUsername(), userDetails.getUser().getRole().name()));
    }

    /**
     * Endpoint per registrare un nuovo utente nel sistema.
     *
     * @param registerRequest dati dell'utente da registrare
     * @return messaggio di conferma con HTTP 201 Created
     */
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);
        return ResponseEntity.status(201).body("User registered successfully");
    }

    /**
     * Classe interna che rappresenta la risposta JSON al login.
     * Contiene il token JWT, username e ruolo dell'utente autenticato.
     */
    public static class JwtResponse {
        private String token;
        private String username;
        private String role;

        /**
         * Costruttore per inizializzare la risposta JWT.
         *
         * @param token    il token JWT generato
         * @param username nome utente autenticato
         * @param role     ruolo assegnato all'utente
         */
        public JwtResponse(String token, String username, String role) {
            this.token = token;
            this.username = username;
            this.role = role;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }
    }
}
