package com.taskmanager.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro di sicurezza che intercetta ogni richiesta HTTP una volta per richiesta
 * (OncePerRequestFilter).
 * Il filtro estrae il token JWT dall'header Authorization, lo valida,
 * carica i dettagli utente e aggiorna il contesto di sicurezza Spring Security.
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;
    private final CustomUserDetailsService userDetailsService;

    /**
     * Costruttore con dependency injection di JwtUtils e CustomUserDetailsService.
     *
     * @param jwtUtils utility per gestire i JWT
     * @param userDetailsService servizio per caricare i dettagli utente
     */
    @Autowired
    public JwtAuthFilter(JwtUtils jwtUtils, CustomUserDetailsService userDetailsService) {
        this.jwtUtils = jwtUtils;
        this.userDetailsService = userDetailsService;
    }

    /**
     * Metodo principale del filtro che esegue la logica di autenticazione.
     *
     * @param request richiesta HTTP in ingresso
     * @param response risposta HTTP
     * @param filterChain catena di filtri da eseguire dopo questo
     * @throws ServletException in caso di errore servlet
     * @throws IOException in caso di errore IO
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Legge l'header Authorization (es: "Bearer <token>")
        final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        // Se header assente o non inizia con "Bearer ", passa al prossimo filtro senza autenticare
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Estrae il token JWT dalla stringa (rimuovendo "Bearer ")
        final String jwt = authHeader.substring(7);

        // Estrae il nome utente dal token JWT
        final String username = jwtUtils.extractUsername(jwt);

        // Se c'è un username e nessuna autenticazione è presente nel contesto sicurezza
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // Carica i dettagli utente dal database o da altro storage
            var userDetails = userDetailsService.loadUserByUsername(username);

            // Valida il token JWT (firma, scadenza, ecc.)
            if (jwtUtils.validateToken(jwt)) {
                // Crea un token di autenticazione Spring Security con i dettagli utente e ruoli
                var authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                // Imposta i dettagli della richiesta HTTP nel token di autenticazione
                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );
                // Aggiorna il contesto di sicurezza con l'utente autenticato
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // Continua la catena di filtri (importante sempre chiamare)
        filterChain.doFilter(request, response);
    }
}
