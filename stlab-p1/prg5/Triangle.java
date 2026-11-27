package prg5;

public class Triangle {

    public static String classifyTriangle(int a, int b, int c) {

        // Check for invalid sides
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Invalid Triangle";
        }

        // Triangle inequality condition
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Invalid Triangle";
        }

        // Equilateral triangle
        if (a == b && b == c) {
            return "Equilateral Triangle";
        }

        // Isosceles triangle
        if (a == b || b == c || a == c) {
            return "Isosceles Triangle";
        }

        // Scalene triangle
        return "Scalene Triangle";
    }

    public static void main(String[] args) {

        int a = 3;
        int b = 4;
        int c = 5;

        System.out.println("Triangle Type: "
                + classifyTriangle(a, b, c));
    }
}