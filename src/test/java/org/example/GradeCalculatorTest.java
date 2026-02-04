package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {

    @Test
    public void testLetterGradeA() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("A", calc.getLetterGrade(95));
    }

    @Test
    public void testLetterGradeB() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("B", calc.getLetterGrade(85));
    }

    @Test
    public void testLetterGradeC() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("C", calc.getLetterGrade(75));
    }

    @Test
    public void testLetterGradeD() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("D", calc.getLetterGrade(65));
    }

    @Test
    public void testLetterGradeF() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("F", calc.getLetterGrade(50));
    }

    @Test
    public void testPassing() {
        GradeCalculator calc = new GradeCalculator();
        assertTrue(calc.isPassing(75));
        assertFalse(calc.isPassing(55));
    }

    @Test
    public void testCalculateAverage() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {90, 80, 70};
        assertEquals(80, calc.calculateAverage(grades));
    }

    @Test
    public void testCalculateAverageEmpty() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {};
        assertEquals(0, calc.calculateAverage(grades));
    }
}