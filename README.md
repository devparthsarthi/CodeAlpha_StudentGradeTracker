# Student Grade Tracker

A basic Java console application for managing student records and subject-wise grades using MySQL and JDBC. Built as a CodeAlpha Java Programming internship task.

## Features

- Add, view, search, update and delete student records
- Add or update marks for a student's subject
- View subject-wise grades
- Generate a student report
- Calculate average, highest and lowest marks
- Assign a letter grade based on the average
- Store data persistently in MySQL
- Validate user input and use prepared statements

## Technology

- Java 17+
- Maven
- MySQL 8+
- JDBC (MySQL Connector/J)

## Project structure

```text
StudentGradeTracker/
├── src/main/java/com/codealpha/tracker/
│   ├── Main.java
│   ├── database/DBConnection.java
│   ├── dao/StudentDAO.java
│   ├── dao/GradeDAO.java
│   ├── model/Student.java
│   ├── model/Grade.java
│   ├── service/GradeService.java
│   └── util/InputUtil.java
├── sql/schema.sql
├── pom.xml
└── README.md
```

## Prerequisites

Install:
1. JDK 17 or later
2. MySQL Server
3. Apache Maven

MySQL Workbench is optional but useful for running and inspecting SQL.

## Database setup

1. Start your MySQL server.
2. Open MySQL Workbench or a MySQL terminal.
3. Run the contents of `sql/schema.sql`.

This creates the `student_grade_tracker` database and its `students` and `grades` tables.

## Configure database credentials

The application reads these environment variables:

- `SGT_DB_URL` (optional; default: `jdbc:mysql://localhost:3306/student_grade_tracker`)
- `SGT_DB_USER` (optional; default: `root`)
- `SGT_DB_PASSWORD` (recommended; no default password)

### Windows PowerShell

Set these values in the terminal before running:

```powershell
$env:SGT_DB_USER="root"
$env:SGT_DB_PASSWORD="your_mysql_password"
$env:SGT_DB_URL="jdbc:mysql://localhost:3306/student_grade_tracker"
```

Use your actual MySQL username and password. Do not commit credentials to GitHub.

## Run the application

From the project root:

```bash
mvn clean compile
mvn exec:java
```

Maven downloads the MySQL JDBC driver automatically.

## Menu

1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Add / Update Subject Grade
7. View Student Grades
8. Generate Student Report
9. Exit

## Grade scale

| Average | Letter grade |
|---:|:---|
| 90–100 | A+ |
| 80–89.99 | A |
| 70–79.99 | B |
| 60–69.99 | C |
| 50–59.99 | D |
| 40–49.99 | E |
| Below 40 | F |

The average is calculated from the subjects that have grades recorded. It is not weighted by credits.

## Notes and limitations

- Each student can have one grade record per subject. Adding the same subject again updates its marks.
- Deleting a student also deletes that student's grades through the database foreign-key cascade.
- Email is optional, but if supplied it must be unique.
- This is an educational console project, not a production student information system.
