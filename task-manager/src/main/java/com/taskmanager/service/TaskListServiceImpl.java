package com.taskmanager.service;

import com.taskmanager.dto.TaskListDTO;
import com.taskmanager.entity.TaskList;
import com.taskmanager.entity.User;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.TaskListMapper;
import com.taskmanager.repository.TaskListRepository;
import com.taskmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementazione del servizio per la gestione delle TaskList.
 * Gestisce creazione, recupero e cancellazione di task list legate a utenti.
 */
@Service
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;
    private final UserRepository userRepository;

    /**
     * Costruttore con dependency injection di repository.
     *
     * @param taskListRepository repository per le task list
     * @param userRepository repository per gli utenti
     */
    @Autowired
    public TaskListServiceImpl(TaskListRepository taskListRepository, UserRepository userRepository) {
        this.taskListRepository = taskListRepository;
        this.userRepository = userRepository;
    }

    /**
     * Crea una nuova TaskList associata a un utente proprietario.
     *
     * @param dto DTO con i dati della nuova lista da creare
     * @param ownerUsername username dell'utente proprietario
     * @return DTO della task list creata
     * @throws ResourceNotFoundException se l'utente proprietario non esiste
     */
    @Override
    public TaskListDTO createTaskList(TaskListDTO dto, String ownerUsername) {
        User owner = userRepository.findByUsername(ownerUsername)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", ownerUsername));

        TaskList entity = new TaskList(dto.getName(), dto.getDescription(), owner);
        entity.setIsPublic(dto.getIsPublic() != null ? dto.getIsPublic() : false);

        TaskList saved = taskListRepository.save(entity);
        return TaskListMapper.toDTO(saved, false);
    }

    /**
     * Recupera tutte le task list di un dato utente, includendo i task in esse contenuti.
     *
     * @param username username dell'utente proprietario
     * @return lista di DTO delle task list dell'utente
     * @throws ResourceNotFoundException se l'utente non esiste
     */
    @Override
    public List<TaskListDTO> getAllListsByUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        return taskListRepository.findByOwner(user).stream()
                .map(taskList -> TaskListMapper.toDTO(taskList, true))
                .collect(Collectors.toList());
    }

    /**
     * Recupera una singola task list per ID, includendo i task.
     *
     * @param id identificativo della task list
     * @return DTO della task list
     * @throws ResourceNotFoundException se la task list non esiste
     */
    @Override
    public TaskListDTO getListById(Long id) {
        TaskList taskList = taskListRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TaskList", "id", id));

        return TaskListMapper.toDTO(taskList, true);
    }

    /**
     * Elimina una task list identificata da ID solo se l'utente è il proprietario.
     *
     * @param id identificativo della task list da eliminare
     * @param username username dell'utente che richiede la cancellazione
     * @throws ResourceNotFoundException se la task list non esiste
     * @throws SecurityException se l'utente non è autorizzato a eliminare la lista
     */
    @Override
    public void deleteTaskList(Long id, String username) {
        TaskList taskList = taskListRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TaskList", "id", id));

        if (!taskList.getOwner().getUsername().equals(username)) {
            throw new SecurityException("You are not authorized to delete this list.");
        }

        taskListRepository.delete(taskList);
    }
}
