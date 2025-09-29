package com.taskmanager.service;

import com.taskmanager.dto.TaskListDTO;
import com.taskmanager.entity.TaskList;
import com.taskmanager.entity.User;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.TaskListMapper;
import com.taskmanager.repository.TaskListRepository;
import com.taskmanager.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Estensione per abilitare Mockito nel test
@ExtendWith(MockitoExtension.class)
public class TaskListServiceImplTest {

    // Mock per il repository delle TaskList
    @Mock
    private TaskListRepository taskListRepository;

    // Mock per il repository degli User
    @Mock
    private UserRepository userRepository;

    // Istanza del service con mock iniettati automaticamente
    @InjectMocks
    private TaskListServiceImpl taskListService;

    // Utente mockato usato nei test
    private User mockUser;
    // TaskList mockata usata nei test
    private TaskList mockTaskList;

    // Setup eseguito prima di ogni test per inizializzare mockUser e mockTaskList
    @BeforeEach
    void setUp() {
        mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");

        mockTaskList = new TaskList();
        mockTaskList.setId(10L);
        mockTaskList.setName("My List");
        mockTaskList.setDescription("Descrizione");
        mockTaskList.setIsPublic(true);
        mockTaskList.setOwner(mockUser);
        mockTaskList.setCreatedAt(LocalDateTime.now());
    }

    // Test per la creazione di una TaskList con successo
    @Test
    void createTaskList_success() {
        // DTO con i dati della nuova TaskList
        TaskListDTO dto = new TaskListDTO();
        dto.setName("My List");
        dto.setDescription("Descrizione");
        dto.setIsPublic(true);

        // Simulo ricerca utente per username: restituisce mockUser
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));
        // Simulo salvataggio TaskList: assegno id 10 all'oggetto salvato
        when(taskListRepository.save(any(TaskList.class))).thenAnswer(invocation -> {
            TaskList arg = invocation.getArgument(0);
            arg.setId(10L);
            return arg;
        });

        // Chiamo il metodo createTaskList del service
        TaskListDTO result = taskListService.createTaskList(dto, "testuser");

        // Assert sul risultato non nullo e campi corretti
        assertNotNull(result);
        assertEquals("My List", result.getName());
        assertEquals(true, result.getIsPublic());

        // Verifico le chiamate ai repository per findByUsername e save
        verify(userRepository, times(1)).findByUsername("testuser");
        verify(taskListRepository, times(1)).save(any(TaskList.class));
    }

    // Test per il caso in cui l'utente non viene trovato durante la creazione
    @Test
    void createTaskList_userNotFound_throwsException() {
        TaskListDTO dto = new TaskListDTO();
        dto.setName("My List");

        // Simulo findByUsername che restituisce empty
        when(userRepository.findByUsername("missingUser")).thenReturn(Optional.empty());

        // Controllo che venga lanciata ResourceNotFoundException
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            taskListService.createTaskList(dto, "missingUser");
        });

        // Controllo che il messaggio dell'eccezione contenga "User"
        assertTrue(ex.getMessage().contains("User"));
        // Verifico chiamata a findByUsername e nessun salvataggio
        verify(userRepository, times(1)).findByUsername("missingUser");
        verify(taskListRepository, never()).save(any());
    }

    // Test per recuperare tutte le liste di un utente con successo
    @Test
    void getAllListsByUser_success() {
        // Simulo findByUsername che restituisce l'utente mockato
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));
        // Simulo findByOwner che restituisce una lista con mockTaskList
        when(taskListRepository.findByOwner(mockUser)).thenReturn(Arrays.asList(mockTaskList));

        // Recupero tutte le liste per l'utente
        List<TaskListDTO> lists = taskListService.getAllListsByUser("testuser");

        // Controlli su risultato non nullo e contenuto corretto
        assertNotNull(lists);
        assertEquals(1, lists.size());
        assertEquals("My List", lists.get(0).getName());

        // Verifico le chiamate ai repository
        verify(userRepository, times(1)).findByUsername("testuser");
        verify(taskListRepository, times(1)).findByOwner(mockUser);
    }

    // Test caso utente non trovato nel recupero delle liste
    @Test
    void getAllListsByUser_userNotFound_throwsException() {
        // Simulo utente non trovato
        when(userRepository.findByUsername("missingUser")).thenReturn(Optional.empty());

        // Verifico che venga lanciata eccezione ResourceNotFoundException
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            taskListService.getAllListsByUser("missingUser");
        });

        // Messaggio deve contenere "User"
        assertTrue(ex.getMessage().contains("User"));
        // Verifico chiamate fatte
        verify(userRepository, times(1)).findByUsername("missingUser");
        verify(taskListRepository, never()).findByOwner(any());
    }

    // Test recupero di una lista per id con successo
    @Test
    void getListById_success() {
        // Simulo findById che restituisce la TaskList mockata
        when(taskListRepository.findById(10L)).thenReturn(Optional.of(mockTaskList));

        // Chiamo il metodo getListById
        TaskListDTO dto = taskListService.getListById(10L);

        // Verifico che il DTO non sia nullo e contenga i dati attesi
        assertNotNull(dto);
        assertEquals(10L, dto.getId());
        assertEquals("My List", dto.getName());

        // Verifico la chiamata al repository
        verify(taskListRepository, times(1)).findById(10L);
    }

    // Test recupero lista per id non trovato: eccezione attesa
    @Test
    void getListById_notFound_throwsException() {
        // Simulo findById che non trova nulla
        when(taskListRepository.findById(99L)).thenReturn(Optional.empty());

        // Verifico che venga lanciata ResourceNotFoundException
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            taskListService.getListById(99L);
        });

        // Messaggio deve contenere "TaskList"
        assertTrue(ex.getMessage().contains("TaskList"));
        verify(taskListRepository, times(1)).findById(99L);
    }

    // Test cancellazione lista con successo
    @Test
    void deleteTaskList_success() {
        // Simulo findById che restituisce la TaskList mockata
        when(taskListRepository.findById(10L)).thenReturn(Optional.of(mockTaskList));

        // Verifico che non venga lanciata eccezione durante la cancellazione
        assertDoesNotThrow(() -> {
            taskListService.deleteTaskList(10L, "testuser");
        });

        // Verifico le chiamate a findById e delete
        verify(taskListRepository, times(1)).findById(10L);
        verify(taskListRepository, times(1)).delete(mockTaskList);
    }

    // Test cancellazione lista non trovata: eccezione attesa
    @Test
    void deleteTaskList_notFound_throwsException() {
        // Simulo findById che non trova nulla
        when(taskListRepository.findById(99L)).thenReturn(Optional.empty());

        // Verifico che venga lanciata eccezione ResourceNotFoundException
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            taskListService.deleteTaskList(99L, "testuser");
        });

        // Messaggio contiene "TaskList"
        assertTrue(ex.getMessage().contains("TaskList"));
        verify(taskListRepository, times(1)).findById(99L);
        verify(taskListRepository, never()).delete(any());
    }

    // Test cancellazione lista non autorizzata (utente non proprietario): eccezione SecurityException
    @Test
    void deleteTaskList_unauthorized_throwsSecurityException() {
        // Creo un altro utente diverso dal proprietario
        User otherUser = new User();
        otherUser.setUsername("otherUser");
        mockTaskList.setOwner(otherUser);

        // Simulo findById che restituisce la TaskList il cui proprietario è diverso
        when(taskListRepository.findById(10L)).thenReturn(Optional.of(mockTaskList));

        // Controllo che venga lanciata SecurityException per utente non autorizzato
        SecurityException ex = assertThrows(SecurityException.class, () -> {
            taskListService.deleteTaskList(10L, "testuser");
        });

        // Messaggio di eccezione deve contenere "not authorized"
        assertTrue(ex.getMessage().contains("not authorized"));
        verify(taskListRepository, times(1)).findById(10L);
        verify(taskListRepository, never()).delete(any());
    }
}
