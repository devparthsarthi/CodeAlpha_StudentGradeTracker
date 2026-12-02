package com.codealpha.tracker;

import com.codealpha.tracker.dao.GradeDAO;
import com.codealpha.tracker.dao.StudentDAO;
import com.codealpha.tracker.model.Grade;
import com.codealpha.tracker.model.Student;
import com.codealpha.tracker.service.GradeService;
import com.codealpha.tracker.util.InputUtil;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final InputUtil input = new InputUtil(scanner);
    private final StudentDAO studentDAO = new StudentDAO();
    private final GradeDAO gradeDAO = new GradeDAO();
    private final GradeService gradeService = new GradeService();

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("\n==================================");
        System.out.println("       STUDENT GRADE TRACKER");
        System.out.println("==================================");

        try {
            // Opening a connection verifies that the database is reachable.
            try (var connection = com.codealpha.tracker.database.DBConnection.getConnection()) {
                System.out.println("Database connection successful.");
            }
        } catch (SQLException e) {
            System.out.println("Could not connect to MySQL: " + e.getMessage());
            System.out.println("Check MySQL is running, the database exists, and credentials are set.");
            return;
        }

        boolean running = true;
        while (running) {
            showMenu();
            int choice = input.readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 6 -> addOrUpdateGrade();
                    case 7 -> viewStudentGrades();
                    case 8 -> viewStudentReport();
                    case 9 -> running = false;
                    default -> System.out.println("Invalid choice. Select 1-9.");
                }
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
            }
        }
        System.out.println("Thank you for using Student Grade Tracker.");
        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n--------------- MENU ---------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Add / Update Subject Grade");
        System.out.println("7. View Student Grades");
        System.out.println("8. Generate Student Report");
        System.out.println("9. Exit");
        System.out.println("------------------------------------");
    }

    private void addStudent() throws SQLException {
        String name = input.readRequired("Student name: ");
        String email = input.readOptional("Email (optional): ");
        String course = input.readRequired("Course: ");
        int id = studentDAO.addStudent(new Student(name, email, course));
        System.out.println("Student added successfully. Student ID: " + id);
    }

    private void viewAllStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        printStudents(students);
    }

    private void searchStudent() throws SQLException {
        System.out.println("1. Search by ID");
        System.out.println("2. Search by name");
        int option = input.readInt("Choose search type: ");
        if (option == 1) {
            Optional<Student> student = studentDAO.findById(input.readInt("Student ID: "));
            if (student.isPresent()) printStudents(List.of(student.get()));
            else System.out.println("Student not found.");
        } else if (option == 2) {
            List<Student> students = studentDAO.searchByName(input.readRequired("Name to search: "));
            if (students.isEmpty()) System.out.println("No matching students found.");
            else printStudents(students);
        } else {
            System.out.println("Invalid search option.");
        }
    }

    private void updateStudent() throws SQLException {
        int id = input.readInt("Student ID to update: ");
        Optional<Student> found = studentDAO.findById(id);
        if (found.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        Student current = found.get();
        System.out.println("Press Enter to keep the current value.");
        String name = input.readOptional("Name [" + current.getName() + "]: ");
        String email = input.readOptional("Email [" + current.getEmail() + "]: ");
        String course = input.readOptional("Course [" + current.getCourse() + "]: ");
        if (!name.isBlank()) current.setName(name);
        if (!email.isBlank()) current.setEmail(email);
        if (!course.isBlank()) current.setCourse(course);
        System.out.println(studentDAO.updateStudent(current)
                ? "Student updated successfully." : "No changes were saved.");
    }

    private void deleteStudent() throws SQLException {
        int id = input.readInt("Student ID to delete: ");
        String confirm = input.readRequired("Delete this student and all grades? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println(studentDAO.deleteStudent(id)
                    ? "Student deleted successfully." : "Student not found.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private void addOrUpdateGrade() throws SQLException {
        int studentId = input.readInt("Student ID: ");
        Optional<Student> student = studentDAO.findById(studentId);
        if (student.isEmpty()) {
            System.out.println("Student not found. Add the student first.");
            return;
        }
        String subject = input.readRequired("Subject: ");
        double marks = input.readMarks("Marks (0-100): ");
        gradeDAO.addOrUpdateGrade(studentId, subject, marks);
        System.out.println("Grade saved. If the subject already existed, its marks were updated.");
    }

    private void viewStudentGrades() throws SQLException {
        int id = input.readInt("Student ID: ");
        Optional<Student> student = studentDAO.findById(id);
        if (student.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        printGrades(student.get(), gradeDAO.getGradesForStudent(id));
    }

    private void viewStudentReport() throws SQLException {
        int id = input.readInt("Student ID: ");
        Optional<Student> student = studentDAO.findById(id);
        if (student.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        List<Grade> grades = gradeDAO.getGradesForStudent(id);
        System.out.println("\n============= STUDENT REPORT =============");
        System.out.println("ID     : " + student.get().getStudentId());
        System.out.println("Name   : " + student.get().getName());
        System.out.println("Email  : " + student.get().getEmail());
        System.out.println("Course : " + student.get().getCourse());
        printGrades(student.get(), grades);
        if (!grades.isEmpty()) {
            double average = gradeService.average(grades);
            System.out.printf("Average       : %.2f%n", average);
            System.out.printf("Highest marks : %.2f%n", gradeService.highest(grades));
            System.out.printf("Lowest marks  : %.2f%n", gradeService.lowest(grades));
            System.out.println("Final grade   : " + gradeService.letterGrade(average));
        } else {
            System.out.println("No grades available for this student.");
        }
        System.out.println("==========================================");
    }

    private void printGrades(Student student, List<Grade> grades) {
        System.out.println("\nGrades for " + student.getName() + " (ID: " + student.getStudentId() + ")");
        if (grades.isEmpty()) {
            System.out.println("No grades recorded.");
            return;
        }
        System.out.printf("%-8s %-25s %s%n", "GradeID", "Subject", "Marks");
        for (Grade grade : grades) {
            System.out.printf("%-8d %-25s %.2f%n",
                    grade.getGradeId(), grade.getSubject(), grade.getMarks());
        }
    }

    private void printStudents(List<Student> students) {
        System.out.printf("%-8s %-25s %-30s %s%n", "ID", "Name", "Email", "Course");
        for (Student student : students) {
            System.out.printf("%-8d %-25s %-30s %s%n",
                    student.getStudentId(), student.getName(),
                    student.getEmail(), student.getCourse());
        }
    }
}
