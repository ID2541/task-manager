package com.taskmanager.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO per la richiesta di registrazione di un nuovo utente.
 * Contiene i dati necessari per creare un nuovo account.
 */
public class RegisterRequest {

    /**
     * Nome utente per la registrazione.
     * Deve essere obbligatorio e con lunghezza compresa tra 3 e 50 caratteri.
     */
    @NotBlank(message = "Il nome utente è obbligatorio")
    @Size(min = 3, max = 50, message = "Il nome utente deve essere tra 3 e 50 caratteri")
    private String username;

    /**
     * Email dell'utente.
     * Deve essere obbligatoria e in formato valido di email.
     */
    @NotBlank(message = "L'email è obbligatoria")
    @Email(message = "Email non valida")
    private String email;

    /**
     * Password per l'account.
     * Deve essere obbligatoria e con almeno 6 caratteri.
     */
    @NotBlank(message = "La password è obbligatoria")
    @Size(min = 6, message = "La password deve contenere almeno 6 caratteri")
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
     * Restituisce l'email.
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Imposta l'email.
     * @param email email da impostare
     */
    public void setEmail(String email) {
        this.email = email;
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
