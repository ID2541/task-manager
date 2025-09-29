package com.taskmanager.service;

import com.taskmanager.dto.TaskDTO;

import java.util.List;

/**
 * Interfaccia per il servizio di gestione dei Task.
 * Definisce le operazioni CRUD relative ai task associati a task list.
 */
public interface TaskService {

    /**
     * Crea un nuovo task associato a una task list specifica.
     *
     * @param dto DTO con i dati del task da creare
     * @param taskListId ID della task list a cui associare il task
     * @return DTO del task creato
     */
    TaskDTO createTask(TaskDTO dto, Long taskListId);

    /**
     * Recupera tutti i task associati a una task list.
     *
     * @param taskListId ID della task list
     * @return lista di DTO dei task associati alla task list
     */
    List<TaskDTO> getTasksByListId(Long taskListId);

    /**
     * Aggiorna un task esistente identificato da taskId e associato a una task list.
     *
     * @param taskListId ID della task list
     * @param taskId ID del task da aggiornare
     * @param dto DTO con i nuovi dati del task
     * @return DTO del task aggiornato
     */
    TaskDTO updateTask(Long taskListId, Long taskId, TaskDTO dto);

    /**
     * Elimina un task specifico associato a una task list.
     *
     * @param taskListId ID della task list
     * @param taskId ID del task da eliminare
     */
    void deleteTask(Long taskListId, Long taskId);
}
