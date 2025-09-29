package com.taskmanager.service;

import com.taskmanager.dto.TaskDTO;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.TaskList;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.TaskMapper;
import com.taskmanager.repository.TaskListRepository;
import com.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementazione del servizio per la gestione dei task.
 * Offre operazioni CRUD per i task associati a task list.
 */
@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    /**
     * Costruttore con dependency injection.
     *
     * @param taskRepository repository per la gestione dei task
     * @param taskListRepository repository per la gestione delle task list
     */
    @Autowired
    public TaskServiceImpl(TaskRepository taskRepository, TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    /**
     * Crea un nuovo task associato a una task list.
     *
     * @param dto DTO con i dati del task da creare
     * @param taskListId ID della task list a cui associare il task
     * @return DTO del task creato
     * @throws ResourceNotFoundException se la task list non esiste
     */
    @Override
    public TaskDTO createTask(TaskDTO dto, Long taskListId) {
        TaskList list = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new ResourceNotFoundException("TaskList", "id", taskListId));

        Task task = TaskMapper.toEntity(dto);
        task.setTaskList(list);

        Task saved = taskRepository.save(task);
        return TaskMapper.toDTO(saved);
    }

    /**
     * Recupera tutti i task associati a una task list specifica.
     *
     * @param taskListId ID della task list
     * @return lista di DTO dei task associati
     */
    @Override
    public List<TaskDTO> getTasksByListId(Long taskListId) {
        return taskRepository.findByTaskListId(taskListId).stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Aggiorna un task esistente identificato da taskId e appartenente a una task list.
     *
     * @param taskListId ID della task list
     * @param taskId ID del task da aggiornare
     * @param dto DTO con i dati aggiornati del task
     * @return DTO del task aggiornato
     * @throws ResourceNotFoundException se task o task list non esistono
     * @throws IllegalArgumentException se il task non appartiene alla task list specificata
     */
    @Override
    public TaskDTO updateTask(Long taskListId, Long taskId, TaskDTO dto) {
        TaskList list = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new ResourceNotFoundException("TaskList", "id", taskListId));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId));

        if (!task.getTaskList().getId().equals(taskListId)) {
            throw new IllegalArgumentException("La task non appartiene alla taskList specificata");
        }

        if (dto.getTitle() != null) task.setTitle(dto.getTitle());
        if (dto.getDescription() != null) task.setDescription(dto.getDescription());
        if (dto.getDueDate() != null) task.setDueDate(dto.getDueDate());
        if (dto.getStatus() != null) task.setStatus(dto.getStatus());
        task.setCompleted(dto.isCompleted());

        Task updated = taskRepository.save(task);
        return TaskMapper.toDTO(updated);
    }

    /**
     * Elimina un task specifico appartenente a una task list.
     *
     * @param taskListId ID della task list
     * @param taskId ID del task da eliminare
     * @throws ResourceNotFoundException se il task non esiste
     * @throws IllegalArgumentException se il task non appartiene alla task list specificata
     */
    @Override
    public void deleteTask(Long taskListId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId));

        if (!task.getTaskList().getId().equals(taskListId)) {
            throw new IllegalArgumentException("La task non appartiene alla task list specificata");
        }

        taskRepository.delete(task);
    }
}
