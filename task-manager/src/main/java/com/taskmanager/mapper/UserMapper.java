package com.taskmanager.mapper;

import com.taskmanager.dto.UserDTO;
import com.taskmanager.entity.Role;
import com.taskmanager.entity.User;

/**
 * Mapper per la conversione tra l'entità User e il DTO UserDTO.
 * Fornisce metodi statici per la conversione in entrambe le direzioni.
 */
public class UserMapper {

    /**
     * Converte un'entità User in un UserDTO.
     * Copia i campi principali e converte il ruolo da enum a stringa.
     *
     * @param user entità User da convertire
     * @return UserDTO corrispondente, oppure null se l'input è null
     */
    public static UserDTO toDTO(User user) {
        if (user == null) return null;

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());

        // Converte il ruolo da enum a stringa, se presente
        dto.setRole(user.getRole() != null ? user.getRole().name() : null);

        return dto;
    }

    /**
     * Converte un UserDTO in un'entità User.
     * Copia i campi principali e converte il ruolo da stringa a enum.
     * Imposta il ruolo di default USER se non specificato.
     *
     * @param dto UserDTO da convertire
     * @return entità User corrispondente, oppure null se l'input è null
     */
    public static User toEntity(UserDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setId(dto.getId());
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());

        // Converte la stringa ruolo in enum Role, con default USER se null
        if (dto.getRole() != null) {
            user.setRole(Role.valueOf(dto.getRole()));
        } else {
            user.setRole(Role.USER); // valore di default
        }

        return user;
    }
}
