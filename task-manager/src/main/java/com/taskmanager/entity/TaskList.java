package com.taskmanager.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entità JPA che rappresenta una lista di task.
 * Ogni lista ha un nome, una descrizione, un flag di visibilità pubblica, timestamp di creazione e aggiornamento,
 * un proprietario (utente) e una lista di task associati.
 */
@Entity
@Table(name = "task_lists")
public class TaskList {

    /**
     * Identificativo univoco della lista.
     * Generato automaticamente con strategia IDENTITY.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome della lista, campo obbligatorio.
     */
    @Column(nullable = false)
    private String name;

    /**
     * Descrizione della lista, max 500 caratteri.
     */
    @Column(length = 500)
    private String description;

    /**
     * Flag che indica se la lista è pubblica o privata.
     * Default: false (privata).
     */
    @Column(nullable = false)
    private Boolean isPublic = false;

    /**
     * Timestamp di creazione, impostato automaticamente.
     */
    @CreationTimestamp
    private LocalDateTime createdAt;

    /**
     * Timestamp di ultimo aggiornamento, aggiornato automaticamente.
     */
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    /**
     * Proprietario della lista: relazione ManyToOne verso User.
     * FetchType.LAZY per caricare il proprietario solo se necessario.
     * Campo non nullabile.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    /**
     * Lista di task associati a questa lista.
     * Relazione OneToMany, con cascade su tutte le operazioni e rimozione orfani abilitata.
     */
    @OneToMany(mappedBy = "taskList", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> tasks = new ArrayList<>();

    /**
     * Costruttore vuoto richiesto da JPA.
     */
    public TaskList() {}

    /**
     * Costruttore per creare una nuova TaskList con nome, descrizione e proprietario.
     * La lista è privata di default.
     *
     * @param name nome della lista
     * @param description descrizione della lista
     * @param owner proprietario della lista
     */
    public TaskList(String name, String description, User owner) {
        this.name = name;
        this.description = description;
        this.owner = owner;
        this.isPublic = false;
    }

    // Getter e setter

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public Boolean getIsPublic() { return isPublic; }

    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public User getOwner() { return owner; }

    public void setOwner(User owner) { this.owner = owner; }

    public List<Task> getTasks() { return tasks; }

    public void setTasks(List<Task> tasks) { this.tasks = tasks; }

    /**
     * Aggiunge una task alla lista e imposta la relazione bidirezionale.
     *
     * @param task task da aggiungere
     */
    public void addTask(Task task) {
        tasks.add(task);
        task.setTaskList(this);
    }

    /**
     * Rimuove una task dalla lista e pulisce la relazione bidirezionale.
     *
     * @param task task da rimuovere
     */
    public void removeTask(Task task) {
        tasks.remove(task);
        task.setTaskList(null);
    }
}
