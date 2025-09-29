package com.taskmanager.security;

import com.taskmanager.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Implementazione personalizzata di UserDetails per integrare l'entità User
 * con il sistema di sicurezza di Spring Security.
 * Espone username, password, ruoli e stato account.
 */
public class CustomUserDetails implements UserDetails {

    /**
     * Entità User associata.
     */
    private final User user;

    /**
     * Costruttore con User da incapsulare.
     *
     * @param user entità User
     */
    public CustomUserDetails(User user) {
        this.user = user;
    }

    /**
     * Restituisce la lista delle autorità (ruoli) dell'utente,
     * mappando il ruolo User in un GrantedAuthority con prefisso "ROLE_".
     *
     * @return collection di GrantedAuthority
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));
    }

    /**
     * Restituisce la password crittografata dell'utente.
     *
     * @return password
     */
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    /**
     * Restituisce lo username dell'utente.
     *
     * @return username
     */
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    /**
     * Indica se l'account non è scaduto.
     * In questo caso sempre true.
     *
     * @return true
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Indica se l'account non è bloccato.
     * In questo caso sempre true.
     *
     * @return true
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * Indica se le credenziali non sono scadute.
     * In questo caso sempre true.
     *
     * @return true
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Indica se l'utente è abilitato.
     * In questo caso sempre true.
     *
     * @return true
     */
    @Override
    public boolean isEnabled() {
        return true;
    }

    /**
     * Restituisce l'entità User incapsulata.
     *
     * @return oggetto User
     */
    public User getUser() {
        return user;
    }
}
