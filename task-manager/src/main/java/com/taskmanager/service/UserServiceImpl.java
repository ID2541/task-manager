package com.taskmanager.service;

import com.taskmanager.dto.UserDTO;
import com.taskmanager.entity.Role;
import com.taskmanager.entity.User;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.UserMapper;
import com.taskmanager.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementazione del servizio di gestione utenti.
 * Fornisce operazioni per registrare, creare, recuperare e gestire utenti.
 */
@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Costruttore con iniezione delle dipendenze.
     *
     * @param userRepository repository per l'accesso ai dati utenti
     * @param passwordEncoder encoder per la codifica delle password
     */
    @Autowired
    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registra un nuovo utente con ruolo USER e password di default codificata.
     *
     * @param userDTO dati dell'utente da registrare
     * @return DTO dell'utente salvato
     */
    @Override
    public UserDTO registerUser(UserDTO userDTO) {
        User user = UserMapper.toEntity(userDTO);
        user.setRole(Role.USER);
        user.setPassword(passwordEncoder.encode("defaultPassword"));
        userRepository.save(user);
        return UserMapper.toDTO(user);
    }

    /**
     * Cerca un utente per username.
     *
     * @param username nome utente
     * @return Optional contenente l'utente se trovato
     */
    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    /**
     * Recupera tutti gli utenti presenti nel sistema.
     *
     * @return lista di DTO utenti
     */
    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Recupera un utente tramite ID o lancia eccezione se non trovato.
     *
     * @param id identificativo univoco
     * @return DTO utente
     * @throws ResourceNotFoundException se utente non esiste
     */
    @Override
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return UserMapper.toDTO(user);
    }

    /**
     * Crea un nuovo utente senza codifica della password (da migliorare).
     *
     * @param userDTO dati utente
     * @return DTO utente creato
     */
    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = UserMapper.toEntity(userDTO);
        userRepository.save(user);
        return UserMapper.toDTO(user);
    }

    /**
     * Registra un utente fornendo anche la password in chiaro,
     * che viene codificata prima del salvataggio.
     *
     * @param userDTO dati dell'utente
     * @param rawPassword password in chiaro
     * @return DTO utente registrato
     */
    @Override
    public UserDTO registerUserWithPassword(UserDTO userDTO, String rawPassword) {
        User user = UserMapper.toEntity(userDTO);
        user.setRole(Role.USER);
        user.setPassword(passwordEncoder.encode(rawPassword));
        userRepository.save(user);
        return UserMapper.toDTO(user);
    }
}
