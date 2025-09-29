package com.taskmanager.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Data Transfer Object per rappresentare un utente.
 * Contiene i dati principali per la gestione degli utenti nel sistema.
 */
public class UserDTO {

    /**
     * Identificativo univoco dell'utente.
     */
    private Long id;

    /**
     * Nome utente univoco per l'autenticazione.
     * Obbligatorio, lunghezza tra 3 e 50 caratteri.
     */
    @NotBlank(message = "Il nome utente è obbligatorio")
    @Size(min = 3, max = 50, message = "Il nome utente deve essere tra 3 e 50 caratteri")
    private String username;

    /**
     * Email dell'utente.
     * Obbligatoria e deve essere in formato valido.
     */
    @NotBlank(message = "L'email è obbligatoria")
    @Email(message = "Email non valida")
    private String email;

    /**
     * Ruolo assegnato all'utente (es. USER, ADMIN).
     */
    private String role;

    /** Costruttore vuoto richiesto per la deserializzazione */
    public UserDTO() {}

    /**
     * Costruttore con i campi principali.
     * @param id identificativo utente
     * @param username nome utente
     * @param email email utente
     */
    public UserDTO(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    /** @return l'id utente */
    public Long getId() { return id; }

    /** @param id imposta l'id utente */
    public void setId(Long id) { this.id = id; }

    /** @return il nome utente */
    public String getUsername() { return username; }

    /** @param username imposta il nome utente */
    public void setUsername(String username) { this.username = username; }

    /** @return l'email dell'utente */
    public String getEmail() { return email; }

    /** @param email imposta l'email dell'utente */
    public void setEmail(String email) { this.email = email; }

    /** @return il ruolo dell'utente */
    public String getRole() { return role; }

    /** @param role imposta il ruolo dell'utente */
    public void setRole(String role) { this.role = role; }
}
