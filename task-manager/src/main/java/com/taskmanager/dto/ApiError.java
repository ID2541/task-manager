package com.taskmanager.dto;

import java.time.LocalDateTime;

/**
 * Classe che rappresenta un oggetto di errore utilizzato per restituire
 * informazioni strutturate in caso di eccezioni nelle API REST.
 */
public class ApiError {

    /** Codice di stato HTTP dell'errore. */
    private int status;

    /** Messaggio di errore descrittivo. */
    private String message;

    /** Data e ora in cui l'errore si è verificato. */
    private LocalDateTime timestamp;

    /**
     * Costruttore che inizializza un nuovo oggetto di errore API.
     *
     * @param status  codice di stato HTTP dell'errore
     * @param message messaggio descrittivo dell'errore
     */
    public ApiError(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Restituisce il codice di stato HTTP dell'errore.
     *
     * @return codice di stato HTTP
     */
    public int getStatus() {
        return status;
    }

    /**
     * Restituisce il messaggio descrittivo dell'errore.
     *
     * @return messaggio di errore
     */
    public String getMessage() {
        return message;
    }

    /**
     * Restituisce la data e l'ora in cui si è verificato l'errore.
     *
     * @return timestamp dell'errore
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
