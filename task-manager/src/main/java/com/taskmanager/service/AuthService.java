package com.taskmanager.service;

import com.taskmanager.dto.LoginRequest;
import com.taskmanager.dto.RegisterRequest;
import com.taskmanager.dto.UserDTO;
import com.taskmanager.controller.AuthController.JwtResponse;

/**
 * Interfaccia per i servizi di autenticazione e registrazione utenti.
 */
public interface AuthService {

    /**
     * Effettua il login dell'utente con le credenziali fornite.
     *
     * @param loginRequest oggetto contenente username e password
     * @return risposta JWT contenente token, username e ruolo
     */
    JwtResponse login(LoginRequest loginRequest);

    /**
     * Registra un nuovo utente nel sistema.
     *
     * @param registerRequest oggetto contenente dati per la registrazione (username, email, password)
     * @return dati dell'utente appena registrato
     */
    UserDTO register(RegisterRequest registerRequest);
}
