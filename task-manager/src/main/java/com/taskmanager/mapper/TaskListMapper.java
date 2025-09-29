package com.taskmanager.mapper;

import com.taskmanager.dto.TaskDTO;
import com.taskmanager.dto.TaskListDTO;
import com.taskmanager.entity.TaskList;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe Mapper per convertire tra entità TaskList e il relativo DTO TaskListDTO.
 * Fornisce metodi statici per la conversione, con la possibilità di includere o escludere
 * le task associate nella conversione.
 */
public class TaskListMapper {

    /**
     * Converte un'entità TaskList in un TaskListDTO senza includere le task.
     *
     * @param taskList entità TaskList da convertire
     * @return TaskListDTO con i dati base senza task, oppure null se l'input è null
     */
    public static TaskListDTO toDTO(TaskList taskList) {
        return toDTO(taskList, false);
    }

    /**
     * Converte un'entità TaskList in un TaskListDTO.
     * Se includeTasks è true, converte anche le task associate.
     *
     * @param taskList entità TaskList da convertire
     * @param includeTasks true per includere le task convertite nel DTO
     * @return TaskListDTO con i dati della lista e opzionalmente le task, oppure null se l'input è null
     */
    public static TaskListDTO toDTO(TaskList taskList, boolean includeTasks) {
        if (taskList == null) return null;

        TaskListDTO dto = new TaskListDTO();
        dto.setId(taskList.getId());
        dto.setName(taskList.getName());
        dto.setDescription(taskList.getDescription());
        dto.setIsPublic(taskList.getIsPublic());
        dto.setCreatedAt(taskList.getCreatedAt());

        // Se richiesto, mappa anche le task correlate usando TaskMapper
        if (includeTasks && taskList.getTasks() != null) {
            List<TaskDTO> taskDTOs = taskList.getTasks().stream()
                    .map(TaskMapper::toDTO)
                    .collect(Collectors.toList());
            dto.setTasks(taskDTOs);
        }

        return dto;
    }
}
