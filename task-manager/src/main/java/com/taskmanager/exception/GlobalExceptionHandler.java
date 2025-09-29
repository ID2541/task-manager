package com.taskmanager.exception;

import com.taskmanager.dto.ApiError;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

/**
 * Gestore globale delle eccezioni per il progetto.
 * Estende ResponseEntityExceptionHandler per gestire errori di validazione nei metodi @Valid.
 * Fornisce gestione centralizzata delle eccezioni con risposte personalizzate.
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Gestisce l'eccezione ResourceNotFoundException.
     * Restituisce HTTP 404 con un oggetto ApiError contenente il messaggio di errore.
     *
     * @param ex eccezione ResourceNotFoundException
     * @return ResponseEntity con ApiError e status 404
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(ResourceNotFoundException ex) {
        ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Gestisce l'eccezione ConstraintViolationException (violazioni vincoli di validazione).
     * Restituisce HTTP 400 Bad Request con messaggio di errore.
     *
     * @param ex eccezione ConstraintViolationException
     * @return ResponseEntity con ApiError e status 400
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleConstraintViolation(ConstraintViolationException ex) {
        ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Gestisce tutte le altre eccezioni generiche non gestite specificatamente.
     * Restituisce HTTP 500 Internal Server Error con messaggio di errore generico.
     *
     * @param ex eccezione generica
     * @return ResponseEntity con ApiError e status 500
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGenericException(Exception ex) {
        ApiError error = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    /**
     * Override per gestire errori di validazione sui parametri annotati con @Valid.
     * Crea una mappa dei campi non validi e relativi messaggi d'errore.
     * Restituisce HTTP 400 Bad Request con dettagli errori in ApiError.
     *
     * @param ex eccezione MethodArgumentNotValidException
     * @param headers headers HTTP della risposta
     * @param status codice HTTP dello stato
     * @param request contesto della richiesta web
     * @return ResponseEntity con ApiError contenente errori di validazione
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        Map<String, String> errors = new HashMap<>();
        // Raccoglie tutti gli errori di validazione dei campi
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        ApiError error = new ApiError(status.value(), errors.toString());
        return ResponseEntity.status(status).body(error);
    }
}
