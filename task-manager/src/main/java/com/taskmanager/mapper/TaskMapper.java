package com.taskmanager.mapper;

import com.taskmanager.dto.TaskDTO;
import com.taskmanager.entity.Task;

/**
 * Mapper per la conversione tra l'entità Task e il DTO TaskDTO.
 * Fornisce metodi statici per la conversione in entrambe le direzioni.
 */
public class TaskMapper {

    /**
     * Converte un'entità Task in un TaskDTO.
     * Copia i campi principali e imposta anche l'id della TaskList associata se presente.
     *
     * @param task entità Task da convertire
     * @return TaskDTO corrispondente, oppure null se l'input è null
     */
    public static TaskDTO toDTO(Task task) {
        if (task == null) return null;

        TaskDTO dto = new TaskDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setDueDate(task.getDueDate());
        dto.setStatus(task.getStatus());
        dto.setCompleted(task.isCompleted()); // Stato completato

        // Se la task è associata a una task list, setta l'id della task list nel DTO
        if (task.getTaskList() != null) {
            dto.setTaskListId(task.getTaskList().getId());
        }

        return dto;
    }

    /**
     * Converte un TaskDTO in un'entità Task.
     * Imposta i campi principali, ma non imposta la task list (gestita esternamente).
     *
     * @param dto TaskDTO da convertire
     * @return entità Task corrispondente, oppure null se l'input è null
     */
    public static Task toEntity(TaskDTO dto) {
        if (dto == null) return null;

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDueDate(dto.getDueDate());
        task.setStatus(dto.getStatus());
        task.setCompleted(dto.isCompleted()); // Stato completato

        // Nota: la task list associata deve essere impostata esternamente se necessario
        return task;
    }
}
