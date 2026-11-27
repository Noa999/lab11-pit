package mn.edu.must.sqat;

// ЛАБ 11 — B1: яг утгын assertion; B2: зааг утгын тестүүд.

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    static final double EPS = 1e-9;

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() { calc = new ScholarshipCalculator(); }

    // ================= B1: яг утгууд =================

    @Test
    void letterGrade_exactValuesForAllRanges() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    @Test
    void gpa_exactValues() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}), EPS);
        assertEquals(1.5, calc.gpa(new double[]{75, 65}), EPS);
        assertEquals(0.0, calc.gpa(new double[]{40}), EPS);
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    @Test
    void scholarship_exactPercents() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }

    // ================= B2: letterGrade зааг =================

    @Test
    void letterGrade_range_limits_0_and_100_are_valid() {
        assertEquals("F", calc.letterGrade(0));
        assertEquals("A", calc.letterGrade(100));
    }

    @Test
    void letterGrade_boundary_90() {
        assertEquals("A", calc.letterGrade(90));
        assertEquals("B", calc.letterGrade(89.99));
    }

    @Test
    void letterGrade_boundary_80() {
        assertEquals("B", calc.letterGrade(80));
        assertEquals("C", calc.letterGrade(79.99));
    }

    @Test
    void letterGrade_boundary_70() {
        assertEquals("C", calc.letterGrade(70));
        assertEquals("D", calc.letterGrade(69.99));
    }

    @Test
    void letterGrade_boundary_60() {
        assertEquals("D", calc.letterGrade(60));
        assertEquals("F", calc.letterGrade(59.99));
    }

    // ================= B2: gpa бүх үсгэн дүн =================

    @Test
    void gpa_eachLetterGradeContributesItsPoints() {
        assertEquals(4.0, calc.gpa(new double[]{90}), EPS);   // A
        assertEquals(3.0, calc.gpa(new double[]{80}), EPS);   // B
        assertEquals(2.0, calc.gpa(new double[]{70}), EPS);   // C
        assertEquals(1.0, calc.gpa(new double[]{60}), EPS);   // D
        assertEquals(0.0, calc.gpa(new double[]{59.99}), EPS); // F
    }

    @Test
    void gpa_averagesOverAllScores() {
        assertEquals(2.0, calc.gpa(new double[]{100, 0}), EPS);
        assertEquals(2.0, calc.gpa(new double[]{90, 80, 70, 60, 59.99}), EPS);
    }

    // ================= B2: scholarship оролтын хязгаар =================

    @Test
    void scholarship_gpaZeroAndCreditsZeroAreValid() {
        assertEquals(0, calc.scholarship(0.0, 0, false));
        assertEquals(0, calc.scholarship(0.0, 5, false));
        assertEquals(50, calc.scholarship(3.0, 0, false));
    }

    @Test
    void scholarship_gpaFourIsValid() {
        assertEquals(100, calc.scholarship(4.0, 15, false));
    }

    @Test
    void scholarship_negativeGpa_throws() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(-0.1, 10, false));
    }

    @Test
    void scholarship_violationGivesZeroEvenWithTopGradesAndCredits() {
        assertEquals(0, calc.scholarship(3.9, 16, true));
    }

    // ================= B2: scholarship дүрмийн зааг =================

    @Test
    void scholarship_boundary_gpa38_credits15_gives100() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(70, calc.scholarship(3.79, 15, false)); // gpa багадсан
        assertEquals(70, calc.scholarship(3.8, 14, false));  // кредит багадсан
        assertEquals(70, calc.scholarship(3.9, 14, false));  // зөвхөн кредит дутсан
        assertEquals(70, calc.scholarship(3.7, 15, false));  // зөвхөн gpa дутсан
    }

    @Test
    void scholarship_boundary_gpa34_credits12_gives70() {
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.39, 12, false)); // gpa багадсан
        assertEquals(50, calc.scholarship(3.4, 11, false));  // кредит багадсан
        assertEquals(50, calc.scholarship(3.5, 11, false));  // зөвхөн кредит дутсан
        assertEquals(50, calc.scholarship(3.3, 12, false));  // зөвхөн gpa дутсан
    }

    @Test
    void scholarship_boundary_gpa30_gives50() {
        assertEquals(50, calc.scholarship(3.0, 5, false));
        assertEquals(0, calc.scholarship(2.99, 20, false));
    }
}
