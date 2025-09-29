package com.taskmanager.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Entità JPA che rappresenta una singola task nel sistema.
 * Contiene informazioni sul titolo, descrizione, scadenza, stato, completamento e appartenenza a una lista di task.
 */
@Entity
@Table(name = "tasks")
public class Task {

    /**
     * Identificativo univoco della task.
     * Generato automaticamente con strategia IDENTITY.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Titolo della task.
     */
    private String title;

    /**
     * Descrizione dettagliata della task.
     */
    private String description;

    /**
     * Data di scadenza della task.
     */
    private LocalDate dueDate;

    /**
     * Stato corrente della task, rappresentato dall'enum Status.
     * Salvato nel database come stringa.
     */
    @Enumerated(EnumType.STRING)
    private Status status;

    /**
     * Flag che indica se la task è completata.
     */
    private boolean completed;

    /**
     * Molteplici task possono appartenere a una singola lista di task.
     * Relazione ManyToOne verso TaskList.
     * FetchType.LAZY per caricare la lista solo se necessario.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_list_id")
    private TaskList taskList;

    // Getter e setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public TaskList getTaskList() {
        return taskList;
    }

    public void setTaskList(TaskList taskList) {
        this.taskList = taskList;
    }
}
