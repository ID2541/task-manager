package com.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO per la richiesta di login dell'utente.
 * Contiene i dati necessari per effettuare l'autenticazione.
 */
public class LoginRequest {

    /**
     * Nome utente (username) richiesto per il login.
     * Non può essere vuoto o nullo.
     */
    @NotBlank(message = "Il nome utente è obbligatorio")
    private String username;

    /**
     * Password richiesta per il login.
     * Non può essere vuota o nulla.
     */
    @NotBlank(message = "La password è obbligatoria")
    private String password;

    /**
     * Restituisce il nome utente.
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Imposta il nome utente.
     * @param username nome utente da impostare
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Restituisce la password.
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Imposta la password.
     * @param password password da impostare
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
