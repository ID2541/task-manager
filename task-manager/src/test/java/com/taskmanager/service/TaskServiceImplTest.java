package com.taskmanager.service;

import com.taskmanager.dto.TaskDTO;
import com.taskmanager.entity.Status;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.TaskList;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.repository.TaskListRepository;
import com.taskmanager.repository.TaskRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Abilita l'uso di Mockito in questo test
@ExtendWith(MockitoExtension.class)
public class TaskServiceImplTest {

    // Mock per il repository delle Task
    @Mock
    private TaskRepository taskRepository;

    // Mock per il repository delle TaskList
    @Mock
    private TaskListRepository taskListRepository;

    // Istanza di TaskServiceImpl con le dipendenze mockate iniettate automaticamente
    @InjectMocks
    private TaskServiceImpl taskService;

    // TaskList mockata usata per i test
    private TaskList mockTaskList;

    // Metodo eseguito prima di ogni test, crea una TaskList di esempio con id 1
    @BeforeEach
    void setUp() {
        mockTaskList = new TaskList();
        mockTaskList.setId(1L);
    }

    // Test del metodo createTask: verifica che una task venga creata correttamente
    @Test
    void createTask_success() {
        Long taskListId = 1L;

        // Creo un DTO di esempio per la task
        TaskDTO dto = new TaskDTO();
        dto.setId(null);
        dto.setTitle("Titolo Task");
        dto.setDescription("Descrizione Task");
        dto.setDueDate(LocalDate.now().plusDays(1));
        dto.setStatus(Status.TODO);
        dto.setTaskListId(taskListId);
        dto.setCompleted(false);

        // Creo un'entità Task come sarebbe salvata nel DB, con id settato
        Task savedTask = new Task();
        savedTask.setId(100L);
        savedTask.setTitle(dto.getTitle());
        savedTask.setDescription(dto.getDescription());
        savedTask.setDueDate(dto.getDueDate());
        savedTask.setStatus(dto.getStatus());
        savedTask.setTaskList(mockTaskList);

        // Simulo la chiamata a findById per restituire la TaskList mockata
        when(taskListRepository.findById(taskListId)).thenReturn(Optional.of(mockTaskList));
        // Simulo la chiamata a save per restituire la task salvata
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        // Chiamo il metodo da testare
        TaskDTO result = taskService.createTask(dto, taskListId);

        // Verifico che il risultato non sia nullo e corrisponda all'entità salvata
        assertNotNull(result);
        assertEquals(savedTask.getId(), result.getId());
        assertEquals(dto.getTitle(), result.getTitle());

        // Verifico che i metodi findById e save siano stati chiamati una volta
        verify(taskListRepository, times(1)).findById(taskListId);
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    // Test per il caso in cui la TaskList non venga trovata: deve sollevare eccezione
    @Test
    void createTask_taskListNotFound_throwsException() {
        Long taskListId = 99L;
        TaskDTO dto = new TaskDTO();

        // Simulo findById che non trova nulla
        when(taskListRepository.findById(taskListId)).thenReturn(Optional.empty());

        // Verifico che venga sollevata ResourceNotFoundException
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            taskService.createTask(dto, taskListId);
        });

        // Controllo che il messaggio contenga "TaskList"
        assertTrue(exception.getMessage().contains("TaskList"));
        // Verifico le chiamate ai repository
        verify(taskListRepository, times(1)).findById(taskListId);
        verify(taskRepository, never()).save(any());
    }

    // Test del recupero delle task di una lista: deve restituire la lista corretta
    @Test
    void getTasksByListId_returnsList() {
        Long taskListId = 1L;

        // Creo due task di esempio associate alla TaskList mockata
        Task task1 = new Task();
        task1.setId(1L);
        task1.setTitle("Task 1");
        task1.setTaskList(mockTaskList);

        Task task2 = new Task();
        task2.setId(2L);
        task2.setTitle("Task 2");
        task2.setTaskList(mockTaskList);

        // Simulo la chiamata al repository per restituire le task
        when(taskRepository.findByTaskListId(taskListId)).thenReturn(Arrays.asList(task1, task2));

        // Chiamo il metodo e ottengo la lista di DTO
        List<TaskDTO> result = taskService.getTasksByListId(taskListId);

        // Verifico che la lista non sia nulla e abbia 2 elementi
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Task 1", result.get(0).getTitle());

        // Verifico che il repository sia stato chiamato una volta
        verify(taskRepository, times(1)).findByTaskListId(taskListId);
    }

    // Test aggiornamento task con successo, controlla che i campi siano modificati correttamente
    @Test
    void updateTask_success() {
        Long taskListId = 1L;
        Long taskId = 1L;

        // Creo una TaskList e una Task esistenti
        TaskList taskList = new TaskList();
        taskList.setId(taskListId);

        Task existingTask = new Task();
        existingTask.setId(taskId);
        existingTask.setTitle("Old Title");
        existingTask.setDescription("Old Description");
        existingTask.setStatus(Status.TODO);
        existingTask.setTaskList(taskList);

        // DTO con dati aggiornati
        TaskDTO updateDTO = new TaskDTO();
        updateDTO.setTitle("New Title");
        updateDTO.setDescription("New Description");
        updateDTO.setStatus(Status.DONE);

        // Simulo repository per trovare TaskList e Task esistenti
        when(taskListRepository.findById(taskListId)).thenReturn(Optional.of(taskList));
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));
        // Simulo salvataggio ritornando la task aggiornata
        when(taskRepository.save(existingTask)).thenReturn(existingTask);

        // Eseguo l'aggiornamento
        TaskDTO result = taskService.updateTask(taskListId, taskId, updateDTO);

        // Verifico i valori aggiornati nel DTO di ritorno
        assertNotNull(result);
        assertEquals(updateDTO.getTitle(), result.getTitle());
        assertEquals(updateDTO.getDescription(), result.getDescription());
        assertEquals(updateDTO.getStatus(), result.getStatus());

        // Verifico le chiamate ai repository
        verify(taskListRepository, times(1)).findById(taskListId);
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, times(1)).save(existingTask);
    }

    // Test aggiornamento task quando la task non viene trovata: eccezione prevista
    @Test
    void updateTask_taskNotFound_throwsException() {
        Long taskListId = 1L;
        Long taskId = 99L;
        TaskDTO dto = new TaskDTO();

        // Creo una TaskList mockata
        TaskList mockList = new TaskList();
        mockList.setId(taskListId);

        // Simulo findById per TaskList e task inesistente
        when(taskListRepository.findById(taskListId)).thenReturn(Optional.of(mockList));
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Controllo che venga lanciata eccezione ResourceNotFoundException
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            taskService.updateTask(taskListId, taskId, dto);
        });

        assertTrue(exception.getMessage().contains("Task"));
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, never()).save(any());
    }

    // Test eliminazione task con successo
    @Test
    void deleteTask_success() {
        Long taskListId = 1L;
        Long taskId = 1L;

        // Creo TaskList e Task esistenti
        TaskList taskList = new TaskList();
        taskList.setId(taskListId);

        Task existingTask = new Task();
        existingTask.setId(taskId);
        existingTask.setTaskList(taskList);

        // Simulo findById e delete
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));
        doNothing().when(taskRepository).delete(existingTask);

        // Verifico che non venga lanciata eccezione durante la cancellazione
        assertDoesNotThrow(() -> {
            taskService.deleteTask(taskListId, taskId);
        });

        // Verifico chiamate ai repository
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, times(1)).delete(existingTask);
    }

    // Test eliminazione task quando task non trovata: eccezione prevista
    @Test
    void deleteTask_taskNotFound_throwsException() {
        Long taskListId = 1L;
        Long taskId = 99L;

        // Simulo task non trovata
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Controllo che venga lanciata eccezione ResourceNotFoundException
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            taskService.deleteTask(taskListId, taskId);
        });

        assertTrue(exception.getMessage().contains("Task"));
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, never()).delete(any());
    }

    // Test eliminazione task quando task non appartiene alla lista: eccezione
    @Test
    void deleteTask_taskNotInTaskList_throwsException() {
        Long requestedListId = 1L;
        Long taskId = 10L;

        // Creo una TaskList diversa da quella richiesta
        TaskList actualTaskList = new TaskList();
        actualTaskList.setId(2L);

        // Task associata ad altra TaskList
        Task task = new Task();
        task.setId(taskId);
        task.setTaskList(actualTaskList);

        // Simulo findById che restituisce task con taskList diversa
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        // Controllo che venga lanciata eccezione IllegalArgumentException con messaggio specifico
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            taskService.deleteTask(requestedListId, taskId);
        });

        assertTrue(ex.getMessage().contains("La task non appartiene"));
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, never()).delete(any());
    }

    // Test aggiornamento task quando task non appartiene alla lista: eccezione
    @Test
    void updateTask_taskNotInTaskList_throwsException() {
        Long requestedListId = 1L;
        Long taskId = 10L;

        TaskList requestedList = new TaskList();
        requestedList.setId(requestedListId);

        TaskList actualList = new TaskList();
        actualList.setId(2L);

        Task task = new Task();
        task.setId(taskId);
        task.setTaskList(actualList);

        TaskDTO dto = new TaskDTO();

        // Simulo findById per lista richiesta e task con lista diversa
        when(taskListRepository.findById(requestedListId)).thenReturn(Optional.of(requestedList));
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        // Controllo che venga lanciata eccezione IllegalArgumentException con messaggio specifico
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTask(requestedListId, taskId, dto);
        });

        assertTrue(ex.getMessage().contains("La task non appartiene"));
        verify(taskRepository, never()).save(any());
    }

    // Test aggiornamento parziale: solo il campo completed viene modificato
    @Test
    void updateTask_partialUpdate_success() {
        Long listId = 1L;
        Long taskId = 5L;

        TaskList list = new TaskList();
        list.setId(listId);

        Task existingTask = new Task();
        existingTask.setId(taskId);
        existingTask.setTaskList(list);
        existingTask.setTitle("Original Title");
        existingTask.setCompleted(false);

        TaskDTO dto = new TaskDTO();
        dto.setCompleted(true); // Solo questo campo modificato

        when(taskListRepository.findById(listId)).thenReturn(Optional.of(list));
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));
        // Simulo save ritornando l'entità passata
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TaskDTO result = taskService.updateTask(listId, taskId, dto);

        assertNotNull(result);
        // Il titolo resta invariato
        assertEquals("Original Title", result.getTitle());
        // Lo stato completed è aggiornato
        assertTrue(result.isCompleted());

        verify(taskListRepository, times(1)).findById(listId);
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    // Test recupero task da lista che non contiene task: deve restituire lista vuota
    @Test
    void getTasksByListId_emptyList_returnsEmptyList() {
        Long listId = 99L;

        // Simulo repository che restituisce lista vuota
        when(taskRepository.findByTaskListId(listId)).thenReturn(new ArrayList<>());

        List<TaskDTO> result = taskService.getTasksByListId(listId);

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(taskRepository, times(1)).findByTaskListId(listId);
    }
}
