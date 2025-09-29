# Progetto TaskList

---

## 1. Descrizione Progettuale e Scelte Architetturali

**TaskManager** è un'applicazione backend RESTful sviluppata in **Java con Spring Boot**, pensata per la gestione di utenti, liste di attività (*TaskList*) e singole attività (*Task*).

### 1.1 Obiettivi principali

- Fornire un sistema sicuro e modulare per la gestione di task organizzati in liste, con utenti autenticati e autorizzati.
- Separare in maniera netta la logica di business dalla persistenza dei dati e dalla presentazione.
- Garantire facilità di test, estensibilità e manutenzione futura.

### 1.2 Architettura generale

- **Spring Boot** per la creazione di API REST con configurazione minimale e integrazione semplificata dei moduli Web, Security e Data JPA.
- **Architettura multilivello**:
    - **Controller**: gestisce le richieste HTTP e le risposte.
    - **Service**: contiene la logica di business e le validazioni.
    - **Repository**: si occupa dell’accesso ai dati tramite JPA/Hibernate.
    - **Entity e DTO**: rappresentano rispettivamente il modello dati persistente e quello esposto tramite le API.
    - **Mapper**: converte tra entity e DTO per mantenere la separazione tra livelli.

### 1.3 Scelte progettuali

- **Autenticazione e autorizzazione JWT con Spring Security**, per un sistema sicuro e stateless.
- **DTO per sicurezza e flessibilità**, evitando di esporre direttamente le entità JPA.
- **Modello dati relazionale**:
    - Un *User* può avere molte *TaskList*.
    - Ogni *TaskList* può contenere molte *Task*.
- **Test unitari con JUnit 5 e Mockito**, per verificare in modo isolato la logica di business.
- **Ambiente replicabile con Docker**, che include MySQL e phpMyAdmin per facilitare la gestione del database.

### 1.4 Funzionalità principali

- Registrazione e login utente, con gestione di ruoli (es. USER, ADMIN).
- Operazioni CRUD su TaskList e Task.
- Controllo degli accessi basato sul proprietario della risorsa.
- API REST documentate e facilmente testabili tramite Postman.

---

## 2. Requisiti di Sistema

- Docker + Docker Compose
- JDK 17 o superiore (per avvio locale del backend)
- Maven (facoltativo, se non si utilizza il wrapper incluso)

---

## 3. Installazione e Avvio

### 3.1 Avvio del Database con Docker

Nella root del progetto è presente il file `docker-compose.yml`, che avvia due container:

- **MySQL** (database relazionale)
- **phpMyAdmin** (interfaccia web per la gestione del database)

Avvio:

```bash
docker-compose up -d

```

Controlla i container attivi:

```bash
docker ps

```

### 3.2 Configurazione del Backend

Verifica i parametri nel file `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/task_manager_db
spring.datasource.username=root
spring.datasource.password=root

```

Modificali se necessario per farli corrispondere ai dati del tuo container MySQL.

### 3.3 Avvio dell'Applicazione

Puoi avviare l'app con il Maven Wrapper incluso:

```bash
./mvnw spring-boot:run

```

L'applicazione sarà disponibile su:

```
http://localhost:8080

```

---

## 4. Testing delle API con Postman

### 4.1 Importazione

- Importa la collection **TaskManager API** (`TaskManager.postman_collection.json`).
- Importa l’environment associato (`TaskManager.postman_environment.json`) con la variabile `{{token}}`.

### 4.2 Flusso di test consigliato

1. **Registrazione utente**
    
    `POST /api/auth/register`
    
    Personalizza username, email e ruolo nel JSON.
    
2. **Login**
    
    `POST /api/auth/login`
    
    Il token JWT viene salvato automaticamente nella variabile `{{token}}`.
    
3. **Autenticazione nelle richieste successive**
    
    Tutte le richieste API protette usano `{{token}}` come Bearer Token nell’header `Authorization`.
    
4. **Gestione utenti**
    - `GET /api/users`: elenco utenti
    - `GET /api/users/{id}`: dettaglio utente per ID
5. **Gestione TaskList**
    - `POST /api/tasklists?ownerUsername={username}`: crea lista
    - `GET /api/tasklists/user/{username}`: lista per utente
    - `GET /api/tasklists/{id}`: lista per ID
    - `DELETE /api/tasklists/{id}?username={username}`: elimina lista
6. **Gestione Task**
    - `POST /api/tasks?taskListId={id}`: crea task
    - `GET /api/tasks/list/{id}`: elenca task di una lista
    - `PUT /api/tasks/{taskListId}/{taskId}`: aggiorna task
    - `DELETE /api/tasks/list/{taskListId}/task/{taskId}`: elimina task
7. **Gestione ruolo ADMIN**
    - Se desideri registrare un utente con ruolo **ADMIN**, puoi farlo tramite l’endpoint `POST /api/auth/register` impostando `"role": "ADMIN"` nel JSON.
    - ⚠️ **Attenzione:** per ragioni di sicurezza, il backend non assegna effettivamente i privilegi da amministratore al momento della registrazione.
    - Devi modificare **manualmente** il ruolo nel database:
        1. Accedi a [phpMyAdmin](http://localhost:8080/phpmyadmin)
        2. Entra con le credenziali MySQL
        3. Apri la tabella `users` e modifica il campo `role` del nuovo utente da `"USER"` a `"ADMIN"`
        4. Salva la modifica

---

### 4.3 Avvertenze

- Effettua sempre il login prima di usare le API protette.
- Il token ha validità limitata; se scaduto, riceverai un errore 401.
- Personalizza i dati delle richieste JSON per simulare casi reali.
- Il sistema effettua controlli sui permessi: solo i proprietari possono modificare o eliminare le proprie risorse.
- Se si prova ad accedere senza token, verrà generato un errore 403.