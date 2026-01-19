Certo 👍
Qui sotto trovi **il README pronto da copiare e incollare così com’è** dentro il file `README.md`.

---

````md
# README – Progetto MVC con Autenticazione JWT e CRUD User

## Descrizione
Questo progetto Java utilizza **Javalin** per costruire un'applicazione **RESTful** con **autenticazione JWT**, strutturata secondo il **pattern MVC**.

L’applicazione fornisce:
- autenticazione tramite JWT
- una **CRUD completa sugli utenti (User)**

### Struttura del progetto
- **Model:** definizione del modello `User`
- **Service:** logica applicativa (`UserService`, `AuthService`)
- **Controller:** gestione delle rotte (`UserController`, `AuthController`)
- **Middleware:** validazione del token JWT (`JwtAuthMiddleware`)

---

## Funzionalità Principali

### 🔐 Autenticazione JWT
- Login con credenziali
- Generazione del token JWT
- Protezione delle rotte tramite middleware

### 👤 Gestione Utenti (CRUD)
- Creazione utente
- Lettura utenti (singolo / lista)
- Aggiornamento utente
- Eliminazione utente
- Accesso alle rotte protette solo con token valido

---

## API Endpoints

## 1️⃣ Autenticazione

### **POST /login**
- **Descrizione:** Autentica l’utente e restituisce un token JWT.
- **Body:** `application/json`
```json
{
  "email": "user@example.com",
  "password": "password"
}
````

* **Risposta:**

```json
{
  "token": "jwt_token_generato"
}
```

---

## 2️⃣ Gestione Utenti (CRUD)

### 🔹 **POST /users**

* **Descrizione:** Crea un nuovo utente.
* **Body:** `application/json`

```json
{
  "email": "newuser@example.com",
  "password": "password"
}
```

---

### 🔹 **GET /users**

* **Descrizione:** Restituisce la lista di tutti gli utenti.
* **Accesso:** Protetto (JWT)
* **Header:**

```
Authorization: Bearer <jwt_token>
```

* **Risposta:**

```json
[
  { "id": 1, "email": "user1@example.com" },
  { "id": 2, "email": "user2@example.com" }
]
```

---

### 🔹 **GET /users/{id}**

* **Descrizione:** Restituisce un singolo utente per ID.
* **Accesso:** Protetto (JWT)

---

### 🔹 **PUT /users/{id}**

* **Descrizione:** Aggiorna i dati di un utente.
* **Accesso:** Protetto (JWT)
* **Body:** `application/json`

```json
{
  "email": "updated@example.com",
  "password": "newpassword"
}
```

---

### 🔹 **DELETE /users/{id}**

* **Descrizione:** Elimina un utente.
* **Accesso:** Protetto (JWT)

---

## Middleware JWT

Le rotte protette utilizzano il middleware `JwtAuthMiddleware`, che:

* legge il token dall’header `Authorization`
* valida il JWT
* inserisce i dati dell’utente autenticato nel `Context`

Esempio header:

```
Authorization: Bearer <jwt_token>
```

---

## Personalizzazione

### 🔑 Chiave JWT

Attualmente la chiave è hardcoded:

```java
private static final String SECRET = "chiave_molto_segreta_che_non_andrebbe_committata";
```

👉 **Consigliato:** usare variabili d’ambiente o file di configurazione.

---

## Come Estendere il Progetto

1. **Aggiungere nuovi modelli**

   * Crea una nuova classe model
   * Implementa il relativo service
   * Aggiungi un controller dedicato

2. **Aggiungere nuove rotte**

   * Registra le rotte nel metodo `registerRoutes`
   * Proteggi le rotte tramite middleware JWT

---

## Tecnologie Utilizzate

* Java
* Javalin
* JWT
* REST API
* Pattern MVC

```
