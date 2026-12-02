# Student Grade Tracker

A Java-based console application for managing student records, tracking subject-wise academic performance, and generating grade reports. The application uses MySQL for persistent data storage and JDBC for database connectivity.

Developed as part of the **CodeAlpha Java Programming Internship**.

---

## Overview

Student Grade Tracker simplifies the process of maintaining student academic records. It allows users to register students, manage their subject-wise marks, calculate academic performance, and generate individual student reports through an interactive command-line interface.

The application follows a modular architecture using Java Object-Oriented Programming principles and connects to a MySQL database using JDBC.

## Features

### Student Management
- Register new students.
- View all registered students.
- Search students by ID or name.
- Update student information.
- Delete student records.

### Grade Management
- Add subject-wise marks.
- Update existing subject grades.
- View individual student grades.
- Validate marks between 0 and 100.
- Maintain unique subject entries for each student.

### Academic Performance Analysis
- Calculate average marks.
- Identify highest marks.
- Identify lowest marks.
- Automatically assign letter grades.
- Generate individual academic performance reports.

### Database Management
- Persistent storage using MySQL.
- JDBC-based database connectivity.
- Relational database structure.
- Foreign key constraints.
- Prepared statements for database operations.

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17+ | Core application development |
| MySQL | Relational database |
| JDBC | Database connectivity |
| Maven | Dependency management and build automation |
| SQL | Database creation and queries |
| VS Code | Development environment |

---

## Project Structure

```text
StudentGradeTracker/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── codealpha/
│                   └── tracker/
│                       │
│                       ├── Main.java
│                       │
│                       ├── model/
│                       │   ├── Student.java
│                       │   └── Grade.java
│                       │
│                       ├── dao/
│                       │   ├── StudentDAO.java
│                       │   └── GradeDAO.java
│                       │
│                       ├── database/
│                       │   └── DBConnection.java
│                       │
│                       ├── service/
│                       │   └── GradeService.java
│                       │
│                       └── util/
│                           └── InputUtil.java
│
├── sql/
│   └── schema.sql
│
├── pom.xml
├── .gitignore
└── README.md
```

---

## Application Architecture

The project follows a layered structure to separate application responsibilities.

| Layer | Responsibility |
|---|---|
| Main | Console interface and application flow |
| Model | Student and Grade data representation |
| DAO | Database operations |
| Database | MySQL connection management |
| Service | Academic calculations and grade assignment |
| Utility | User input and validation |

### Database Design

The application uses two relational tables.

**1. Students**

| Column | Description |
|---|---|
| student_id | Primary key, auto-increment |
| name | Student name |
| email | Student email |
| course | Enrolled course |

**2. Grades**

| Column | Description |
|---|---|
| grade_id | Primary key, auto-increment |
| student_id | Foreign key referencing Students |
| subject | Subject name |
| marks | Marks obtained |

Each student can have multiple subject-grade records.

Deleting a student automatically deletes their associated grades through the foreign key's `ON DELETE CASCADE` constraint.

---

## Grade Calculation System

The application calculates academic performance using the marks recorded for each student.

**Average Marks**

```text
Average = Sum of Subject Marks / Number of Subjects
```

**Highest Marks:** Maximum marks obtained across recorded subjects.

**Lowest Marks:** Minimum marks obtained across recorded subjects.

### Grading Scale

| Average Marks | Grade |
|---|---|
| 90–100 | A+ |
| 80–89.99 | A |
| 70–79.99 | B |
| 60–69.99 | C |
| 50–59.99 | D |
| 40–49.99 | E |
| Below 40 | F |

---

## Installation and Setup

### Prerequisites

Install the following:

- JDK 17 or later
- MySQL Server 8.0 or later
- Apache Maven
- MySQL Workbench (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/CodeAlpha_StudentGradeTracker.git
```

Navigate into the project directory:

```bash
cd CodeAlpha_StudentGradeTracker
```

### 2. Configure the Database

Start MySQL Server and execute the SQL script located at:

```text
sql/schema.sql
```

Alternatively, execute:

```sql
CREATE DATABASE student_grade_tracker;
```

The schema script creates the required database and tables.

### 3. Configure Database Credentials

The application uses environment variables for database configuration.

**Windows PowerShell:**

```powershell
$env:SGT_DB_USER="root"
$env:SGT_DB_PASSWORD="your_mysql_password"
$env:SGT_DB_URL="jdbc:mysql://localhost:3306/student_grade_tracker"
```

Replace the username and password with your actual MySQL credentials.

Do not hardcode database passwords or commit them to GitHub.

### 4. Build the Project

```bash
mvn clean compile
```

Maven automatically downloads the MySQL JDBC driver specified in `pom.xml`.

### 5. Run the Application

```bash
mvn exec:java
```

---

## Application Menu

```text
==================================
       STUDENT GRADE TRACKER
==================================

--------------- MENU ---------------
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Add / Update Subject Grade
7. View Student Grades
8. Generate Student Report
9. Exit
------------------------------------

Enter choice:
```

Select an option to perform the corresponding operation.

---

## Concepts Implemented

This project demonstrates practical implementation of:

- Object-Oriented Programming (OOP)
- Classes and Objects
- Encapsulation
- Constructors and Methods
- Java Collections
- JDBC Connectivity
- SQL Queries and Relational Database Design
- Prepared Statements
- Exception Handling
- Input Validation
- Modular Programming
- Maven Dependency Management

---

## Important Notes

- Each student can have one grade entry per subject.
- Adding marks for an existing subject updates its previous marks.
- Email addresses must be unique when provided.
- The average is calculated using recorded subjects without subject-credit weighting.
- Student records and grades remain stored in MySQL between application sessions.

## Author

**Parthsarthi Sharma**

- GitHub: [devparthsarthi](https://github.com/devparthsarthi)
- LinkedIn: [Parthsarthi Sharma](https://www.linkedin.com/in/parthsarthi-sharma-0b7552306/)

---

## Acknowledgement

Developed as part of the **CodeAlpha Java Programming Internship**, with the objective of applying Java programming, object-oriented design, database connectivity, and problem-solving concepts to a practical application.

---

**Student Grade Tracker | Java + MySQL + JDBC**
