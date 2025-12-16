# README - Progetto MVC con Autenticazione JWT

## Descrizione
Questo progetto Java utilizza Javalin per costruire un'applicazione RESTful con autenticazione JWT. L'app è strutturata secondo il pattern MVC, includendo:

-   **Modello:** Definizione del modello `Student`.
-   **Service:** Gestione della logica applicativa con `StudentService`.
-   **Controller:** Gestione delle rotte per studenti (`StudentController`) e autenticazione (`AuthController`).
-   **Middleware:** Validazione del token JWT con `JwtAuthMiddleware`.

## Funzionalità Principali
1.  **Autenticazione JWT:**
	-   Endpoint per il login (`/login`).
	-   Generazione e validazione di token JWT.
2.  **Rotte per la gestione degli studenti:**
	-   Rotta pubblica per ottenere tutti gli studenti (`/students`).
	-   Rotta autenticata per ottenere dati protetti (`/students/authenticated`).


## API Endpoints

### 1. **Autenticazione**

-   **POST /login**
	-   **Descrizione:** Ottieni un token JWT per accedere alle rotte protette.
	-   **Body:** `application/x-www-form-urlencoded`
		`{"username": "user","password": "password"}`
	
	-   **Risposta:**        
		`{"token": "jwt_token_generato"}`


### 2. **Gestione Studenti**

-   **GET /students**
	
	-   **Descrizione:** Restituisce la lista di studenti (accesso pubblico).
	-   **Risposta:**        
		`[{ "id": 1, "email": "student1@example.com"},
		{ "id": 2, "email": "student2@example.com"}]`

-   **GET /students/authenticated**
	
	-   **Descrizione:** Restituisce un messaggio personalizzato per l'utente autenticato.
	-   **Header:** `Authorization: Bearer <jwt_token>`
	-   **Risposta:**        
		`Hello, <username>. Here is the list of students.`


## Personalizzazione

### 1. **Chiave JWT**

La chiave segreta per la firma JWT è hardcoded:

`private static final String SECRET = "chiave_molto_segreta_che_non_andrebbe_committata";`

Per personalizzarla, sposta la chiave in un file di configurazione o usa variabili d'ambiente.

### 2. **Autenticazione**

Il sistema attualmente utilizza credenziali hardcoded (`user`/`password`). Per integrare un sistema di autenticazione reale:

-   Collega un database
-   Implementa un `AuthService` che verifica le credenziali.

### 3. **Middleware**

Puoi personalizzare la validazione del token JWT nel middleware `JwtAuthMiddleware` per aggiungere ruoli o claim aggiuntivi.

## Come Estendere

1.  **Aggiungere nuovi modelli:**
	-   Crea una nuova classe modello.
	-   Aggiungi un service per gestire la logica applicativa.
	-   Implementa un controller per esporre le API.

2.  **Nuove rotte:**
	-   Registra nuove rotte nei controller esistenti o crea nuovi controller con il metodo `registerRoutes`.