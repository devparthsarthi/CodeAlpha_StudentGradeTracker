package com.codealpha.tracker.model;

public class Grade {
    private int gradeId;
    private int studentId;
    private String subject;
    private double marks;

    public Grade(int gradeId, int studentId, String subject, double marks) {
        this.gradeId = gradeId;
        this.studentId = studentId;
        this.subject = subject;
        this.marks = marks;
    }

    public int getGradeId() { return gradeId; }
    public int getStudentId() { return studentId; }
    public String getSubject() { return subject; }
    public double getMarks() { return marks; }
}
