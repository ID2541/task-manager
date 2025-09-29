package com.taskmanager.repository;

import com.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository JPA per l'entità Task.
 * Fornisce metodi CRUD e query personalizzate per i task.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Restituisce la lista di task associati a una specifica task list identificata dall'id.
     *
     * @param taskListId identificativo della task list
     * @return lista di task appartenenti alla task list specificata
     */
    List<Task> findByTaskListId(Long taskListId);
}
