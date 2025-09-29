package com.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO per la rappresentazione di una lista di task.
 * Contiene informazioni basilari sulla lista e una eventuale lista di task associati.
 */
public class TaskListDTO {

    /**
     * Identificativo univoco della lista.
     */
    private Long id;

    /**
     * Nome della lista.
     * Deve essere obbligatorio e avere una lunghezza compresa tra 3 e 100 caratteri.
     */
    @NotBlank(message = "Il nome della lista è obbligatorio")
    @Size(min = 3, max = 100, message = "Il nome deve essere tra 3 e 100 caratteri")
    private String name;

    /**
     * Descrizione opzionale della lista.
     */
    private String description;

    /**
     * Indica se la lista è pubblica (visibile ad altri utenti).
     */
    private Boolean isPublic;

    /**
     * Data e ora di creazione della lista.
     */
    private LocalDateTime createdAt;

    /**
     * Lista dei task associati a questa lista.
     */
    private List<TaskDTO> tasks;

    // Getter e Setter con JavaDoc

    /** @return l'id della lista */
    public Long getId() {
        return id;
    }

    /** @param id l'id da impostare */
    public void setId(Long id) {
        this.id = id;
    }

    /** @return il nome della lista */
    public String getName() {
        return name;
    }

    /** @param name il nome da impostare */
    public void setName(String name) {
        this.name = name;
    }

    /** @return la descrizione della lista */
    public String getDescription() {
        return description;
    }

    /** @param description la descrizione da impostare */
    public void setDescription(String description) {
        this.description = description;
    }

    /** @return true se la lista è pubblica, false altrimenti */
    public Boolean getIsPublic() {
        return isPublic;
    }

    /** @param isPublic imposta se la lista è pubblica */
    public void setIsPublic(Boolean isPublic) {
        this.isPublic = isPublic;
    }

    /** @return la data e ora di creazione della lista */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /** @param createdAt imposta la data e ora di creazione */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    /** @return la lista dei task associati */
    public List<TaskDTO> getTasks() {
        return tasks;
    }

    /** @param tasks imposta la lista dei task */
    public void setTasks(List<TaskDTO> tasks) {
        this.tasks = tasks;
    }
}
