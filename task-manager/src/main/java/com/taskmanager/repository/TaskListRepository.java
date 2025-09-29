package com.taskmanager.repository;

import com.taskmanager.entity.TaskList;
import com.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository JPA per l'entità TaskList.
 * Fornisce metodi per operazioni CRUD e query personalizzate.
 */
@Repository
public interface TaskListRepository extends JpaRepository<TaskList, Long> {

    /**
     * Trova tutte le task list di proprietà di un dato utente.
     *
     * @param owner utente proprietario delle task list
     * @return lista di task list appartenenti all'utente
     */
    List<TaskList> findByOwner(User owner);

    /**
     * Trova tutte le task list pubbliche (isPublic = true).
     *
     * @return lista di task list pubbliche
     */
    List<TaskList> findByIsPublicTrue();
}
