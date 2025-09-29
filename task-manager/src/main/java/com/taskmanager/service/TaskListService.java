package com.taskmanager.service;

import com.taskmanager.dto.TaskListDTO;

import java.util.List;

public interface TaskListService {

    /**
     * Crea una nuova task list associata all'utente indicato.
     *
     * @param dto            dati della task list da creare
     * @param ownerUsername  username dell'utente proprietario
     * @return TaskListDTO  dati della task list creata
     */
    TaskListDTO createTaskList(TaskListDTO dto, String ownerUsername);

    /**
     * Recupera tutte le task list appartenenti all'utente specificato.
     *
     * @param username username dell'utente
     * @return lista di TaskListDTO
     */
    List<TaskListDTO> getAllListsByUser(String username);

    /**
     * Recupera una task list tramite il suo ID.
     *
     * @param id identificativo della task list
     * @return TaskListDTO con i dati della task list trovata
     */
    TaskListDTO getListById(Long id);

    /**
     * Elimina una task list se l'utente è autorizzato.
     *
     * @param id       identificativo della task list da eliminare
     * @param username username dell'utente che richiede l'eliminazione
     */
    void deleteTaskList(Long id, String username);
}
