package com.taskmanager.security;

import com.taskmanager.entity.User;
import com.taskmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Implementazione personalizzata di UserDetailsService di Spring Security.
 * Serve a caricare i dettagli dell'utente dal database tramite UserRepository
 * per l'autenticazione e autorizzazione.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    /**
     * Costruttore con injection del repository utenti.
     *
     * @param userRepository repository per accedere ai dati utente
     */
    @Autowired
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Carica un utente da username.
     * Se l'utente non esiste, lancia UsernameNotFoundException.
     *
     * @param username nome utente cercato
     * @return oggetto UserDetails personalizzato con informazioni utente e ruoli
     * @throws UsernameNotFoundException se l'utente non viene trovato
     */
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // Cerca l'utente nel repository per username
        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found: " + username));

        // Restituisce un wrapper CustomUserDetails basato sull'entità User
        return new CustomUserDetails(user);
    }
}
