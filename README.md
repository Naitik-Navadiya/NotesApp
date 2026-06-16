# Notes App

A full-stack Notes Application built with Spring Boot, Spring Data JDBC, H2 Database, HTML, CSS, and JavaScript.

## Features

* Create notes
* View all notes
* Update existing notes
* Delete notes
* Persistent database storage using H2 File Database
* Basic input validation

## Tech Stack

### Backend

* Java
* Spring Boot
* Spring Data JDBC
* H2 Database

### Frontend

* HTML
* CSS
* JavaScript
* Fetch API

## Screenshots

### Home Page

(Add screenshot here)

### Creating a Note

(Add screenshot here)

### Updating a Note

(Add screenshot here)

## API Endpoints

| Method | Endpoint         | Description       |
| ------ | ---------------- | ----------------- |
| GET    | /notes           | Get all notes     |
| POST   | /createNote      | Create a new note |
| PUT    | /updateNote/{id} | Update a note     |
| DELETE | /deleteNote/{id} | Delete a note     |

## Database

The application uses an H2 file-based database for persistent storage.

Schema:

```sql
CREATE TABLE note(
    id INT NOT NULL GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description VARCHAR(5000) NOT NULL
);
```

## What I Learned

While building this project I learned:

* CRUD operations
* REST API development
* Spring Boot fundamentals
* Spring Data JDBC
* Fetch API
* Async/Await
* DOM Manipulation
* Event Handling
* Database persistence
* Debugging real-world issues

## Future Improvements

* Better error handling
* Search functionality
* Note categories/tags
* Responsive design improvements
* User authentication
* Pagination

## Running Locally

1. Clone the repository

```bash
git clone https://github.com/Naitik-Navadiya/NotesApp
```

2. Navigate to the project

```bash
cd notes-app
```

3. Run the Spring Boot application

```bash
mvn spring-boot:run
```

4. Open the application in your browser

```text
http://localhost:8080
```

## Author

Built as a learning project to practice full-stack development with Java and Spring Boot.
