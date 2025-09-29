package com.taskmanager.exception;

import com.taskmanager.dto.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Classe gestore globale delle eccezioni per l'API REST.
 * Intercetta eccezioni lanciate dai controller e restituisce risposte HTTP con codice e messaggi di errore.
 */
@ControllerAdvice
public class ApiExceptionHandler {

    /**
     * Gestisce l'eccezione ResourceNotFoundException.
     * Restituisce una risposta HTTP 404 Not Found con un oggetto ApiError contenente il messaggio dell'eccezione.
     *
     * @param ex l'eccezione ResourceNotFoundException lanciata
     * @param request la richiesta HTTP che ha causato l'eccezione
     * @return ResponseEntity contenente ApiError con status 404
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
        ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    /**
     * Gestisce l'eccezione SecurityException.
     * Restituisce una risposta HTTP 403 Forbidden con un messaggio di accesso negato.
     *
     * @param ex l'eccezione SecurityException lanciata
     * @return ResponseEntity contenente ApiError con status 403
     */
    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<ApiError> handleSecurityException(SecurityException ex) {
        ApiError error = new ApiError(HttpStatus.FORBIDDEN.value(), "Access denied: " + ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    /**
     * Gestisce l'eccezione IllegalArgumentException.
     * Restituisce una risposta HTTP 400 Bad Request con il messaggio dell'eccezione.
     *
     * @param ex l'eccezione IllegalArgumentException lanciata
     * @return ResponseEntity contenente ApiError con status 400
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException ex) {
        ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    /**
     * Gestisce tutte le altre eccezioni generiche non gestite specificatamente.
     * Restituisce una risposta HTTP 500 Internal Server Error con messaggio generico.
     * Stampa lo stacktrace per debug.
     *
     * @param ex l'eccezione generica lanciata
     * @return ResponseEntity contenente ApiError con status 500
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGenericException(Exception ex) {
        ApiError error = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(), "An unexpected error occurred");
        ex.printStackTrace(); // log dell'errore
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
