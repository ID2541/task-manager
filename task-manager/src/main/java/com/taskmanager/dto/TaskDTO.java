package com.taskmanager.dto;

import com.taskmanager.entity.Status;
import java.time.LocalDate;

/**
 * Data Transfer Object per rappresentare un Task.
 * Contiene informazioni basilari di un task, come titolo, descrizione, stato e scadenza.
 */
public class TaskDTO {

    /**
     * Identificativo univoco del task.
     */
    private Long id;

    /**
     * Titolo del task.
     */
    private String title;

    /**
     * Descrizione opzionale del task.
     */
    private String description;

    /**
     * Data di scadenza del task.
     */
    private LocalDate dueDate;

    /**
     * Stato attuale del task (TODO, IN_PROGRESS, DONE, ecc.).
     */
    private Status status;

    /**
     * Flag che indica se il task è stato completato.
     */
    private boolean completed;

    /**
     * Identificativo della lista di appartenenza del task.
     */
    private Long taskListId;

    /** @return l'id del task */
    public Long getId() {
        return id;
    }

    /** @param id l'id da impostare */
    public void setId(Long id) {
        this.id = id;
    }

    /** @return il titolo del task */
    public String getTitle() {
        return title;
    }

    /** @param title il titolo da impostare */
    public void setTitle(String title) {
        this.title = title;
    }

    /** @return la descrizione del task */
    public String getDescription() {
        return description;
    }

    /** @param description la descrizione da impostare */
    public void setDescription(String description) {
        this.description = description;
    }

    /** @return la data di scadenza del task */
    public LocalDate getDueDate() {
        return dueDate;
    }

    /** @param dueDate la data di scadenza da impostare */
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    /** @return lo stato del task */
    public Status getStatus() {
        return status;
    }

    /** @param status lo stato da impostare */
    public void setStatus(Status status) {
        this.status = status;
    }

    /** @return true se il task è completato, false altrimenti */
    public boolean isCompleted() {
        return completed;
    }

    /** @param completed imposta se il task è completato */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    /** @return l'id della lista di appartenenza */
    public Long getTaskListId() {
        return taskListId;
    }

    /** @param taskListId imposta l'id della lista di appartenenza */
    public void setTaskListId(Long taskListId) {
        this.taskListId = taskListId;
    }
}
