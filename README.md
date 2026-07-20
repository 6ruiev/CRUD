# Student Management System

A console-based Java application for managing students, subjects, and their grades using a PostgreSQL database.

This project was built to practice Java Core, JDBC, SQL, object-oriented programming, and database design. 
It follows the Repository pattern and separates the application into independent layers responsible for database access, logic, validation, and user interaction.


## Technologies

- Java
- JDBC
- PostgreSQL
- SQL
- IntelliJ IDEA

### Package Overview

|    Package     |            Responsibility              |
|----------------|----------------------------------------|
|     **db**     | Database connection and table creation |
|    **model**   |            Entity classes              |
| **repository** |       Database operations (CRUD)       |
|    **ui**      |   Console menus and user interaction   |
| **validator**  |         User input validation          |


## Database

The application automatically creates all required tables when it starts.

### Tables

|     Table    |         Description        |
|--------------|----------------------------|
| **students** | Stores student information |
| **subjects** | Stores available subjects  |
|  **grades**  | Stores students' grades    |


## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/6ruiev/Student-Management-System.git
```

### 2. Create a PostgreSQL database

```sql
CREATE DATABASE student_management;
```

### 3. Configure environment variables

Create the following environment variables:

|     Variable    |      Description    |
|-----------------|---------------------|
|    **DB_URL**   | JDBC connection URL |
|   **DB_USER**   | PostgreSQL username |
| **DB_PASSWORD** | PostgreSQL password |

Example:

```
DB_URL=jdbc:postgresql://localhost:5432/student_management
DB_USER=postgres
DB_PASSWORD=your_password
```

### 4. Run the application

The required database tables will be created automatically if they do not already exist.
