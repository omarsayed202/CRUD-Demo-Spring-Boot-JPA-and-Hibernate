# CRUD Demo: Spring Boot, JPA and Hibernate

A small command-line application that performs CRUD operations on a MySQL `student` table, using the DAO pattern and the JPA `EntityManager`.

I built it as an exercise while following this [Spring Boot and Hibernate course on Udemy](https://www.udemy.com/course/spring-hibernate-tutorial/).

## What it covers

- Mapping a Java class to a table with JPA annotations (`@Entity`, `@Table`, `@Id`, `@Column`)
- The DAO pattern, with an interface and an `EntityManager` implementation
- Constructor injection
- JPQL queries, including named parameters
- Transactions with `@Transactional`
- Running code at startup with `CommandLineRunner`
- Creating the table from the entity with `ddl-auto`, and logging the generated SQL

## Tech stack

- Java 21
- Spring Boot 4.2.0 (Spring Data JPA starter, Hibernate)
- MySQL
- Maven (wrapper included)

## Project structure

```text
src/main/java/com/jpa/crudDemo
├── CrudDemoApplication.java   # Entry point and demo methods
├── dao
│   ├── StudentDAO.java        # DAO interface
│   └── StudentDAOImpl.java    # EntityManager implementation
└── entity
    └── Student.java           # JPA entity
```

## Getting started

You need JDK 21 and a MySQL server running on `localhost:3306`.

### 1. Create the database and user

```sql
CREATE DATABASE student_tracker;
CREATE USER 'springstudent'@'localhost' IDENTIFIED BY 'springstudent';
GRANT ALL PRIVILEGES ON student_tracker.* TO 'springstudent'@'localhost';
```

Hibernate creates the `student` table on the first run. These credentials are for local practice only. To use different ones, edit `src/main/resources/application.properties`.

### 2. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS or Linux:

```bash
./mvnw spring-boot:run
```

The app runs the selected demo, prints the results and SQL to the console, then exits.

## Choosing an operation

By default, each run inserts four sample students. To try something else, comment or uncomment the calls in `commandLineRunner` in `CrudDemoApplication.java`:

| Demo method | What it does | DAO method |
| --- | --- | --- |
| `createStudent` | Saves one student | `save` |
| `createMultupleStudents` | Saves four students (default) | `save` |
| `readCreatedStudent` | Saves a student, then reads it back by ID | `save`, `findById` |
| `getAllStudents` | Lists all students | `findAll` |
| `getStudentsByLastName` | Lists students with the last name `student` | `findByLastName` |
| `updateStudent` | Changes the first name of the student with ID 1 | `findById`, `update` |
| `deleteStudent` | Deletes the student with ID 5 | `delete` |
| `deleteAllStudents` | Deletes all students and prints the count | `deleteAll` |

The update and delete demos use fixed IDs, so those rows must exist first. If they don't, change `studentId` in the method.

## Tests

The project has one test, which checks that the application context loads. It needs the MySQL database, and it also runs whichever demo is enabled, so it can change your data.

```bash
./mvnw test
```
