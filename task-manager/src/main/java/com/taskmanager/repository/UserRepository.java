package com.taskmanager.repository;

import com.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository JPA per l'entità User.
 * Gestisce operazioni CRUD e query specifiche per gli utenti.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Trova un utente tramite il suo username.
     *
     * @param username nome utente da cercare
     * @return Optional contenente l'utente se presente, altrimenti vuoto
     */
    Optional<User> findByUsername(String username);

    /**
     * Controlla se esiste un utente con uno specifico username.
     *
     * @param username nome utente da verificare
     * @return true se esiste un utente con tale username, false altrimenti
     */
    boolean existsByUsername(String username);

    /**
     * Controlla se esiste un utente con una specifica email.
     *
     * @param email email da verificare
     * @return true se esiste un utente con tale email, false altrimenti
     */
    boolean existsByEmail(String email);
}
