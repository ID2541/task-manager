package com.taskmanager.controller;

import com.taskmanager.dto.UserDTO;
import com.taskmanager.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST per la gestione degli utenti.
 * Tutti gli endpoint sono accessibili solo agli utenti con ruolo ADMIN.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    /**
     * Costruttore con iniezione di dipendenza del servizio utenti.
     *
     * @param userService servizio per la logica di business degli utenti
     */
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Recupera tutti gli utenti registrati nel sistema.
     * Accessibile solo agli utenti con ruolo ADMIN.
     *
     * @return lista di {@link UserDTO}
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * Recupera un utente specifico tramite il suo ID.
     * Accessibile solo agli utenti con ruolo ADMIN.
     *
     * @param id identificativo dell'utente
     * @return {@link UserDTO} dell'utente richiesto
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        UserDTO user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    /**
     * Crea un nuovo utente nel sistema.
     * Accessibile solo agli utenti con ruolo ADMIN.
     *
     * @param userDTO oggetto {@link UserDTO} contenente le informazioni del nuovo utente
     * @return {@link UserDTO} dell'utente creato
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdUser = userService.registerUser(userDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }
}
