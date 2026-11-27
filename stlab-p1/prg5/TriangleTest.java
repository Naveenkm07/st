package prg5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TriangleTest {

    // ==========================================
    // STATEMENT COVERAGE
    // ==========================================

    @Test
    void testEquilateral() {

        assertEquals(
                "Equilateral Triangle",
                Triangle.classifyTriangle(5, 5, 5)
        );
    }

    @Test
    void testIsosceles() {

        assertEquals(
                "Isosceles Triangle",
                Triangle.classifyTriangle(5, 5, 3)
        );
    }

    @Test
    void testScalene() {

        assertEquals(
                "Scalene Triangle",
                Triangle.classifyTriangle(3, 4, 5)
        );
    }

    @Test
    void testInvalidNegativeSide() {

        assertEquals(
                "Invalid Triangle",
                Triangle.classifyTriangle(-1, 4, 5)
        );
    }

    // ==========================================
    // DECISION / BRANCH COVERAGE
    // ==========================================

    @Test
    void testZeroSide() {

        assertEquals(
                "Invalid Triangle",
                Triangle.classifyTriangle(0, 4, 5)
        );
    }

    @Test
    void testTriangleInequality() {

        assertEquals(
                "Invalid Triangle",
                Triangle.classifyTriangle(1, 2, 3)
        );
    }

    @Test
    void testAnotherIsoscelesCase() {

        assertEquals(
                "Isosceles Triangle",
                Triangle.classifyTriangle(3, 4, 4)
        );
    }

    // ==========================================
    // CONDITION COVERAGE
    // ==========================================

    @Test
    void testFirstTriangleInequalityCondition() {

        assertEquals(
                "Invalid Triangle",
                Triangle.classifyTriangle(1, 2, 4)
        );
    }

    @Test
    void testSecondTriangleInequalityCondition() {

        assertEquals(
                "Invalid Triangle",
                Triangle.classifyTriangle(2, 1, 4)
        );
    }

    @Test
    void testThirdTriangleInequalityCondition() {

        assertEquals(
                "Invalid Triangle",
                Triangle.classifyTriangle(2, 4, 1)
        );
    }

    @Test
    void testDifferentEqualSides() {

        assertEquals(
                "Isosceles Triangle",
                Triangle.classifyTriangle(4, 3, 4)
        );
    }
}