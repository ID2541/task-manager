package com.taskmanager.exception;

/**
 * Eccezione personalizzata che rappresenta il caso in cui una risorsa
 * non viene trovata nel sistema.
 * Estende RuntimeException per supportare lanciare eccezioni non verificate.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Costruttore con messaggio formattato.
     * Genera un messaggio standard che indica quale risorsa non è stata trovata,
     * specificando il campo e il valore cercato.
     *
     * @param resource nome della risorsa (es. "User", "Task")
     * @param field nome del campo usato per la ricerca (es. "id")
     * @param value valore del campo usato per la ricerca
     */
    public ResourceNotFoundException(String resource, String field, Object value) {
        super(String.format("%s not found with %s = '%s'", resource, field, value));
    }

    /**
     * Costruttore con messaggio personalizzato.
     *
     * @param message messaggio descrittivo dell'eccezione
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * Costruttore senza parametri.
     * Usa il costruttore di default di RuntimeException.
     */
    public ResourceNotFoundException() {
        super();
    }

    /**
     * Costruttore con messaggio e causa dell'eccezione.
     *
     * @param message messaggio descrittivo dell'eccezione
     * @param cause causa originale dell'eccezione
     */
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
