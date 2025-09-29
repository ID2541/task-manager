package com.taskmanager.service;

import com.taskmanager.dto.UserDTO;
import com.taskmanager.entity.User;

import java.util.List;
import java.util.Optional;

/**
 * Interfaccia per il servizio di gestione degli utenti.
 * Definisce le operazioni di registrazione, ricerca e gestione utenti.
 */
public interface UserService {

    /**
     * Registra un nuovo utente a partire da un UserDTO.
     *
     * @param userDTO dati dell'utente da registrare
     * @return DTO dell'utente registrato
     */
    UserDTO registerUser(UserDTO userDTO);

    /**
     * Cerca un utente per username.
     *
     * @param username nome utente da cercare
     * @return Optional contenente l'utente se trovato, altrimenti vuoto
     */
    Optional<User> findByUsername(String username);

    /**
     * Recupera tutti gli utenti esistenti.
     *
     * @return lista di DTO degli utenti
     */
    List<UserDTO> getAllUsers();

    /**
     * Recupera un utente tramite ID.
     *
     * @param id identificativo univoco dell'utente
     * @return DTO dell'utente corrispondente
     */
    UserDTO getUserById(Long id);

    /**
     * Crea un nuovo utente con i dati forniti.
     *
     * @param userDTO dati dell'utente da creare
     * @return DTO dell'utente creato
     */
    UserDTO createUser(UserDTO userDTO);

    /**
     * Registra un utente fornendo anche la password in chiaro,
     * che verrà codificata internamente.
     *
     * @param userDTO dati dell'utente da registrare
     * @param rawPassword password in chiaro da codificare
     * @return DTO dell'utente registrato
     */
    UserDTO registerUserWithPassword(UserDTO userDTO, String rawPassword);
}
