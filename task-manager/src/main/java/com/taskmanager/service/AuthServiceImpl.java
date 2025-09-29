package com.taskmanager.service;

import com.taskmanager.dto.LoginRequest;
import com.taskmanager.dto.RegisterRequest;
import com.taskmanager.dto.UserDTO;
import com.taskmanager.entity.Role;
import com.taskmanager.entity.User;
import com.taskmanager.controller.AuthController.JwtResponse;
import com.taskmanager.repository.UserRepository;
import com.taskmanager.security.CustomUserDetails;
import com.taskmanager.security.JwtUtils;
import com.taskmanager.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Autowired
    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           JwtUtils jwtUtils,
                           UserService userService,
                           PasswordEncoder passwordEncoder,
                           UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    /**
     * Esegue il login autenticando l'utente tramite username e password.
     * Se l'autenticazione ha successo, genera un token JWT.
     *
     * @param loginRequest dati di login con username e password
     * @return JwtResponse contenente token, username e ruolo
     */
    @Override
    public JwtResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // Imposta il contesto di sicurezza con l'utente autenticato
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Genera token JWT per l'utente autenticato
        String jwt = jwtUtils.generateToken(authentication.getName());

        // Recupera dettagli utente personalizzati
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        // Costruisce e ritorna la risposta contenente il token e i dati utente
        return new JwtResponse(jwt, userDetails.getUsername(), userDetails.getUser().getRole().name());
    }

    /**
     * Registra un nuovo utente, codificando la password e assegnando il ruolo USER.
     *
     * @param registerRequest dati per la registrazione (username, email, password)
     * @return UserDTO con i dati dell'utente appena registrato
     */
    @Override
    public UserDTO register(RegisterRequest registerRequest) {
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());

        // Codifica sicura della password
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        // Ruolo di default USER
        user.setRole(Role.USER);

        // Salva l'utente nel repository
        userRepository.save(user);

        // Converte l'entità in DTO e lo ritorna
        return UserMapper.toDTO(user);
    }
}
