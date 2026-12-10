# Ex-Libris - Reading Tracker Web Application (Delivery 2)

**Course:** Web Development / Full-Stack Programming  
**Institution:** Universidade Federal de Alfenas (UNIFAL-MG)  
**Instructor:** Prof. Rodrigo Martins Pagliares  
**Deadline:** December 11, 2026, 23:59 (Brasília Time)  
**Git Tag:** `delivery-2`  

---

## 👥 Team Member

* **Gabriel Cardoso de Oliveira** - ID / Matrícula: `2026.2.08.003`

---

## 📖 Overview

**Ex-Libris** is a full-stack web application designed to replace a personal reading log (originally kept in a text document) with a structured, automated, and persistent digital library system.

The system enforces a strict architectural separation between **Books** (literary works) and **Readings** (reading logs and wishlist entries). This separation allows a single book to have multiple reading logs across time, while centralizing wishlist tracking, rating management, and status workflows under a single user interface.

---

## 🛠️ Technology Stack

### Backend

* **Java 21** & **Spring Boot 4.x**
* **Spring Data JPA** & **Bean Validation** (`jakarta.validation`)
* **H2 Database** with file-based persistence (`jdbc:h2:file:./data/readingtracker`)
* Layered Architecture: REST Controllers (`/api/*`), Transactional Services (`@Service`), and JPA Repositories (`JpaRepository`)
* Automatic JSON seeding via Jackson upon initial execution (`CommandLineRunner`)

### Frontend

* **Vanilla HTML5**, **CSS3 (Soft Glassmorphism)**, and **Vanilla JavaScript (ES Modules)**
* Asynchronous REST API integration using native browser `fetch()` calls
* Dark AMOLED and Light mode toggle with CSS custom variables
* Strict client-side form validation and dynamic inline error rendering

---

## 🚀 How to Run the Application

### Prerequisites

* **Java 21** (or newer) installed on your system.

### Step-by-Step Execution

1. **Clone the Repository:**

   ```bash
   git clone https://github.com/gco-dev/reading-tracker
   cd reading-tracker
   ```

2. **Run the Application (Single Command):**
   * **Linux / macOS:**

     ```bash
     ./mvnw spring-boot:run
     ```

   * **Windows:**

     ```cmd
     mvnw.cmd spring-boot:run
     ```

3. **Access the Web Interface:**
   Open your browser and navigate to:

   ```text
   http://localhost:8080
   ```

   *(The application will serve static resources from `src/main/resources/static` and automatically seed the database on first boot)*

4. **(Optional) Inspect H2 Database Console:**
   Access the H2 web console at `http://localhost:8080/h2-console`:
   * **JDBC URL:** `jdbc:h2:file:./data/readingtracker`
   * **User:** `sa` | **Password:** *(leave blank)*

---

## 📋 Requirement Checklist (FR-01 to FR-07)

| Requirement | Description | Status |
| :--- | :--- | :---: |
| **FR-01** | **Manage authors:** CRUD operations; prevention of author deletion when linked to books returning HTTP 409 Conflict detailing linked book titles. | **[x] Implemented** |
| **FR-02** | **Manage books:** CRUD operations; authors and themes selected from existing records via interactive Tag Chips. | **[x] Implemented** |
| **FR-03** | **Manage readings:** One-step creation of a book and its initial reading log; cascade deletion of books and their associated readings. | **[x] Implemented** |
| **FR-04** | **Status workflow:** Status transitions (`Want to read`, `Reading`, `Paused`, `Read`, `Abandoned`); validation blocking `yearRead` earlier than `publicationYear` (HTTP 400). | **[x] Implemented** |
| **FR-05** | **Reading log:** Interactive cards and reading history list with status badges and alphabetical sorting options. | **[x] Implemented** |
| **FR-06** | **Validation:** Strict domain rules enforced on both frontend forms and backend DTOs using US English validation messages. | **[x] Implemented** |
| **FR-07** | **Seed data & Reset:** Automatic DB seeding on first boot; functional `/api/reset` endpoint restoring initial H2 state. | **[x] Implemented** |

---

## 🔗 REST API Endpoints & Data Examples

### Available Routes

| Method | Endpoint | Purpose | Status Codes |
| :--- | :--- | :--- | :--- |
| `GET`, `POST` | `/api/authors` | List all authors / Create a new author | 200, 201, 400, 409 |
| `GET`, `DELETE` | `/api/authors/{id}` | Read author / Delete author (HTTP 409 if linked to books) | 200, 204, 404, 409 |
| `GET`, `POST` | `/api/books` | List books / Create book with optional initial reading | 200, 201, 400 |
| `GET`, `PUT`, `DELETE` | `/api/books/{id}` | Read, update, or delete book (cascades to readings) | 200, 204, 404 |
| `GET` | `/api/countries` | List fixed country records | 200 |
| `GET`, `POST`, `PUT`, `DELETE` | `/api/themes` | Manage theme records | 200, 201, 204, 400, 409 |
| `GET`, `POST`, `DELETE` | `/api/readings` | Manage reading log entries | 200, 201, 204, 400, 404 |
| `POST` | `/api/reset` | Reset H2 database and reload `seed.json` | 200 |

---

### Request & Response Examples

#### 1. Author Resource (`/api/authors`)

* **Request (`POST /api/authors`):**

  ```json
  {
    "name": "Alexandre Dumas",
    "countryId": 21
  }
  ```

* **Response (`201 Created`):**

  ```json
  {
    "id": 102,
    "name": "Alexandre Dumas",
    "country": {
      "id": 21,
      "name": "France"
    }
  }
  ```

* **Error Response Example (`DELETE /api/authors/27` - `409 Conflict`):**

  ```json
  {
    "status": 409,
    "message": "Cannot delete author: Author is associated with 2 book(s): Crime and Punishment, The Idiot",
    "errors": []
  }
  ```

#### 2. Book Resource (`/api/books`)

* **Request (`POST /api/books`):**

  ```json
  {
    "title": "The Count of Monte Cristo",
    "publicationYear": 1844,
    "authorIds":,
    "themeIds":,
    "status": "READ",
    "yearRead": 2024,
    "grade": 9.5
  }
  ```

* **Response (`201 Created`):**

  ```json
  {
    "id": 144,
    "title": "The Count of Monte Cristo",
    "publicationYear": 1844,
    "form": null,
    "mode": null,
    "content": null,
    "authors": [
      {
        "id": 102,
        "name": "Alexandre Dumas",
        "country": {
          "id": 21,
          "name": "France"
        }
      }
    ],
    "themes": [
      { "id": 1, "name": "Adventure" },
      { "id": 5, "name": "Revenge" }
    ]
  }
  ```

#### 3. Reading Resource (`/api/readings`)

* **Request (`POST /api/readings`):**

  ```json
  {
    "bookId": 144,
    "status": "READ",
    "yearRead": 2024,
    "grade": 9.5
  }
  ```

* **Response (`201 Created`):**

  ```json
  {
    "id": 144,
    "book": {
      "id": 144,
      "title": "The Count of Monte Cristo"
    },
    "status": "READ",
    "yearRead": 2024,
    "grade": 9.5,
    "recommendedBy": null,
    "priority": null,
    "notes": null
  }
  ```

---

## 🤖 AI Usage Statement

In compliance with Section 10 of the assignment specifications, AI assistance was utilized as follows:

| Tool | Purpose / Usage Description | Affected Components |
| :--- | :--- | :--- |
| **Gemini (Google)** | Architectural planning, prompt engineering, DTO Bean Validation structuring, GlobalExceptionHandler setup, and Glassmorphism CSS refinement. | `BookService.java`, `AuthorService.java`, `GlobalExceptionHandler.java`, `style.css`, `app.js` |

---

## 📹 Video Demonstration Link

* **Video Walkthrough:** `(https://youtu.be/WI6l_S5KDfs?si=twdkalFmt7SAv8gv)` (Maximum 15 minutes demonstration covering application functionality, data persistence across restart, and layered architecture walkthrough)
