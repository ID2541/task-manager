package com.taskmanager.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entità JPA che rappresenta un utente dell'applicazione.
 * Ogni utente ha username, email, password, ruolo, timestamp di creazione e una lista di TaskList di sua proprietà.
 */
@Entity
@Table(name = "users")
public class User {

    /**
     * Identificativo univoco dell'utente.
     * Generato automaticamente con strategia IDENTITY.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome utente, unico e obbligatorio.
     */
    @Column(nullable = false, unique = true)
    private String username;

    /**
     * Email dell'utente, unica e obbligatoria.
     */
    @Column(nullable = false, unique = true)
    private String email;

    /**
     * Password dell'utente, obbligatoria.
     * Si assume che venga salvata in forma crittografata.
     */
    @Column(nullable = false)
    private String password;

    /**
     * Ruolo dell'utente (USER o ADMIN).
     * Salvato come stringa e di default impostato a USER.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    /**
     * Timestamp di creazione dell'utente, impostato automaticamente.
     */
    @CreationTimestamp
    private LocalDateTime createdAt;

    /**
     * Lista delle task list possedute dall'utente.
     * Relazione OneToMany con cascade su tutte le operazioni e rimozione orfani abilitata.
     */
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TaskList> taskLists = new ArrayList<>();

    /**
     * Costruttore vuoto richiesto da JPA.
     */
    public User() {}

    /**
     * Costruttore per creare un nuovo utente con username, email e password.
     * Il ruolo di default è USER.
     *
     * @param username nome utente
     * @param email email utente
     * @param password password utente (crittografata)
     */
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = Role.USER;
    }

    // Getter e setter

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<TaskList> getTaskLists() { return taskLists; }
    public void setTaskLists(List<TaskList> taskLists) { this.taskLists = taskLists; }

    /**
     * Aggiunge una task list alla lista dell'utente e imposta la relazione bidirezionale.
     *
     * @param taskList task list da aggiungere
     */
    public void addTaskList(TaskList taskList) {
        taskLists.add(taskList);
        taskList.setOwner(this);
    }

    /**
     * Rimuove una task list dalla lista dell'utente e pulisce la relazione bidirezionale.
     *
     * @param taskList task list da rimuovere
     */
    public void removeTaskList(TaskList taskList) {
        taskLists.remove(taskList);
        taskList.setOwner(null);
    }
}
