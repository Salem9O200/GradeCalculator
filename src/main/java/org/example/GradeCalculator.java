package org.example;

public class GradeCalculator {


    public String getLetterGrade(double percentage) {
        if (percentage >= 90) return "A";
        if (percentage >= 80) return "B";
        if (percentage >= 70) return "C";
        if (percentage >= 60) return "D";
        return "F";
    }


    public boolean isPassing(double percentage) {
        return percentage >= 60;
    }


    public double calculateAverage(double[] grades) {
        if (grades == null || grades.length == 0) return 0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.length;
    }
}