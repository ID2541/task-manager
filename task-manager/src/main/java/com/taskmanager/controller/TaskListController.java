package com.taskmanager.controller;

import com.taskmanager.dto.TaskListDTO;
import com.taskmanager.service.TaskListService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST per la gestione delle liste di task (TaskList).
 * Fornisce endpoint CRUD protetti da autorizzazioni basate sui ruoli.
 */
@RestController
@RequestMapping("/api/tasklists")
public class TaskListController {

    private final TaskListService taskListService;

    /**
     * Costruttore con iniezione del servizio TaskListService.
     *
     * @param taskListService servizio per la logica di business delle liste
     */
    @Autowired
    public TaskListController(TaskListService taskListService) {
        this.taskListService = taskListService;
    }

    /**
     * Crea una nuova lista di task associata a un utente specifico.
     *
     * @param dto            dati della lista da creare
     * @param ownerUsername  username del proprietario della lista
     * @return la lista creata con codice 201
     */
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping
    public ResponseEntity<TaskListDTO> createTaskList(@Valid @RequestBody TaskListDTO dto,
                                                      @RequestParam String ownerUsername) {
        TaskListDTO created = taskListService.createTaskList(dto, ownerUsername);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Restituisce tutte le liste appartenenti a un determinato utente.
     *
     * @param username nome utente
     * @return lista delle task list associate all'utente
     */
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/user/{username}")
    public ResponseEntity<List<TaskListDTO>> getAllByUser(@PathVariable String username) {
        List<TaskListDTO> lists = taskListService.getAllListsByUser(username);
        return ResponseEntity.ok(lists);
    }

    /**
     * Restituisce una singola lista in base al suo ID.
     *
     * @param id identificativo della lista
     * @return la lista corrispondente
     */
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<TaskListDTO> getListById(@PathVariable Long id) {
        TaskListDTO dto = taskListService.getListById(id);
        return ResponseEntity.ok(dto);
    }

    /**
     * Elimina una lista di task se l'utente è l'autore o un amministratore.
     *
     * @param id       ID della lista da eliminare
     * @param username username dell'utente richiedente
     * @return 204 No Content se la cancellazione va a buon fine
     */
    @PreAuthorize("hasRole('ADMIN') or #username == authentication.name")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskList(@PathVariable Long id,
                                               @RequestParam String username) {
        taskListService.deleteTaskList(id, username);
        return ResponseEntity.noContent().build();
    }
}
