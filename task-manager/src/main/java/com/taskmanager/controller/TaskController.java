package com.taskmanager.controller;

import com.taskmanager.dto.TaskDTO;
import com.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST per la gestione delle task.
 * Fornisce endpoint per creare, leggere, aggiornare e cancellare task.
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    /**
     * Inietta il servizio per la gestione delle task.
     *
     * @param taskService il servizio che implementa la logica per le task
     */
    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * Crea una nuova task all'interno di una specifica task list.
     * Accesso consentito a utenti con ruolo USER o ADMIN.
     *
     * @param dto        i dati della task da creare
     * @param taskListId l'ID della task list in cui inserire la task
     * @return la task creata con status 201 Created
     */
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@Valid @RequestBody TaskDTO dto,
                                              @RequestParam Long taskListId) {
        TaskDTO created = taskService.createTask(dto, taskListId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Restituisce tutte le task appartenenti ad una specifica task list.
     * Accesso consentito a utenti con ruolo USER o ADMIN.
     *
     * @param taskListId l'ID della task list
     * @return lista delle task presenti nella task list
     */
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/list/{taskListId}")
    public ResponseEntity<List<TaskDTO>> getTasksByList(@PathVariable Long taskListId) {
        List<TaskDTO> tasks = taskService.getTasksByListId(taskListId);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Aggiorna una task specifica all'interno di una task list.
     * Accesso consentito a utenti con ruolo USER o ADMIN.
     *
     * @param taskListId l'ID della task list
     * @param taskId     l'ID della task da aggiornare
     * @param dto        i nuovi dati della task
     * @return la task aggiornata
     */
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PutMapping("/{taskListId}/{taskId}")
    public ResponseEntity<TaskDTO> updateTask(@PathVariable Long taskListId,
                                              @PathVariable Long taskId,
                                              @Valid @RequestBody TaskDTO dto) {
        TaskDTO updated = taskService.updateTask(taskListId, taskId, dto);
        return ResponseEntity.ok(updated);
    }

    /**
     * Elimina una task specifica da una task list.
     * Accesso consentito a utenti con ruolo USER o ADMIN.
     *
     * @param taskListId l'ID della task list
     * @param taskId     l'ID della task da eliminare
     * @return risposta HTTP senza contenuto (204 No Content)
     */
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @DeleteMapping("/list/{taskListId}/task/{taskId}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long taskListId,
            @PathVariable Long taskId) {
        taskService.deleteTask(taskListId, taskId);
        return ResponseEntity.noContent().build();
    }
}
