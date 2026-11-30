import java.util.*;

// ============================================================================
// EXPERIMENT 5: Triangle Program - White Box Testing (Page 31-36 of Lab Manual)
// Program: Triangle.java
// Objective: Demonstrate white box testing techniques using JUnit and ECLEMMA:
//   - Statement Coverage
//   - Decision/Branch Coverage
//   - Condition Coverage
//
// Input validation:
//   - Each side must be >= 1 and <= 200
//   - Triangle inequality: each side must be less than sum of other two sides
//
// Output:
//   - "Given dimensions form an equilateral triangle!"
//   - "Given dimensions form an isosceles triangle!"
//   - "Given dimensions form a scalene triangle!"
//   - "Given dimensions do not form a triangle!"
//   - "Enter a valid input!"
// ============================================================================

public class Triangle {

    /**
     * Checks the type of triangle formed by three given sides.
     *
     * @param a side a
     * @param b side b
     * @param c side c
     * @return triangle type description string
     */
    public String check(int a, int b, int c) {

        // Infinite loop structure (as per lab manual)
        while (true) {

            // ================================================================
            // CONDITION 1: Input validity check
            // Each side must be between 1 and 200 (inclusive)
            // ================================================================
            if (a >= 1 && a <= 200 && b >= 1 && b <= 200 && c >= 1 && c <= 200) {

                // ================================================================
                // CONDITION 2: Triangle inequality check
                // Sum of any two sides must be greater than the third side
                // ================================================================
                if ((a < b + c) && (b < a + c) && (c < b + a)) {

                    // ================================================================
                    // Check for equilateral triangle: all three sides equal
                    // ================================================================
                    if (a == b && b == c) {
                        return ("Given dimensions form an equilateral triangle!");
                    }

                    // ================================================================
                    // Check for isosceles triangle: any two sides equal
                    // ================================================================
                    else if (a == b || b == c || c == a) {
                        return("Given dimensions form an isosceles triangle!");
                    }

                    // ================================================================
                    // Scalene triangle: all sides different
                    // ================================================================
                    else {
                        return("Given dimensions form a scalene triangle!");
                    }
                }

                // ================================================================
                // Triangle inequality violated - sides do not form a triangle
                // ================================================================
                else {
                    return("Given dimensions do not form a triangle!");
                }
            }

            // ================================================================
            // Invalid input: sides outside valid range [1, 200]
            // ================================================================
            else {
                return("Enter a valid input!");
            }
        }
    }
}

// ============================================================================
// JUnit Test Cases for Triangle (White Box Coverage)
// These tests should be in a separate file: TriangleTest.java
// ============================================================================

/*
import static org.junit.Assert.*;
import org.junit.Test;

public class TriangleTest {

    // Statement coverage - sides do not form a triangle (1, 2, 3: 1+2=3 not > 3)
    @Test
    public void test1() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(1, 2, 3), "Given dimensions do not form a triangle!");
    }

    // Statement coverage - equilateral triangle (2, 2, 2)
    @Test
    public void test2() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(2, 2, 2), "Given dimensions form an equilateral triangle!");
    }

    // Statement coverage - isosceles triangle (2, 2, 3)
    @Test
    public void test3() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(2, 2, 3), "Given dimensions form an isosceles triangle!");
    }

    // Statement coverage - scalene triangle (4, 5, 6)
    @Test
    public void test4() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(4, 5, 6), "Given dimensions form a scalene triangle!");
    }

    // Statement coverage - invalid input (-4, 5, 6)
    @Test
    public void test5() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(-4, 5, 6), "Enter a valid input!");
    }

    // Branch coverage - isosceles (4, 5, 4)
    @Test
    public void test6() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(4, 5, 4), "Given dimensions form an isosceles triangle!");
    }

    // Branch coverage - isosceles (5, 4, 4)
    @Test
    public void test7() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(5, 4, 4), "Given dimensions form an isosceles triangle!");
    }

    // Branch coverage - not a triangle (7, 4, 2: 4+2=6 not > 7)
    @Test
    public void test8() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(7, 4, 2), "Given dimensions do not form a triangle!");
    }

    // Branch coverage - not a triangle (4, 7, 2: 4+2=6 not > 7)
    @Test
    public void test9() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(4, 7, 2), "Given dimensions do not form a triangle!");
    }

    // Condition coverage - invalid input (4, -5, 6)
    @Test
    public void test10() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(4, -5, 6), "Enter a valid input!");
    }

    // Condition coverage - invalid input (4, 5, -6)
    @Test
    public void test11() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(4, 5, -6), "Enter a valid input!");
    }

    // Condition coverage - invalid input (4, 205, -6) - side > 200
    @Test
    public void test12() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(4, 205, -6), "Enter a valid input!");
    }

    // Condition coverage - invalid input (204, 205, 209) - all sides > 200
    @Test
    public void test13() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(204, 205, 209), "Enter a valid input!");
    }

    // Condition coverage - invalid input (5, 5, 209) - side > 200
    @Test
    public void test14() {
        Triangle t1 = new Triangle();
        assertEquals(t1.check(5, 5, 209), "Enter a valid input!");
    }
}
*/