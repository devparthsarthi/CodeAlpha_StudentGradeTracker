package com.codealpha.tracker.service;

import com.codealpha.tracker.model.Grade;

import java.util.DoubleSummaryStatistics;
import java.util.List;

public class GradeService {
    public double average(List<Grade> grades) {
        return grades.stream().mapToDouble(Grade::getMarks).average().orElse(0.0);
    }

    public double highest(List<Grade> grades) {
        return grades.stream().mapToDouble(Grade::getMarks).max().orElse(0.0);
    }

    public double lowest(List<Grade> grades) {
        return grades.stream().mapToDouble(Grade::getMarks).min().orElse(0.0);
    }

    public String letterGrade(double average) {
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        if (average >= 40) return "E";
        return "F";
    }
}
