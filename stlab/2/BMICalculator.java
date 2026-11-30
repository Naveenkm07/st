import java.util.Scanner;

// ============================================================================
// EXPERIMENT 2: BMI Calculator (Page 14-15 of Lab Manual)
// Program: BMICalculator.java
// Objective: Accept weight (kg) and height (m), compute BMI = weight / height^2,
// and classify:
//   < 18.5: Underweight
//   18.5-24.9: Normal
//   25-29.9: Overweight
//   >= 30: Obese
// ============================================================================

public class BMICalculator {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // ====================================================================
        // INPUT: Accept weight and height from user
        // ====================================================================
        System.out.print("Enter weight in kilograms: ");
        double weight = sc.nextDouble();

        System.out.print("Enter height in meters: ");
        double height = sc.nextDouble();

        // ====================================================================
        // BMI CALCULATION: BMI = weight / (height * height)
        // ====================================================================
        double bmi = weight / (height * height);

        // Display the calculated BMI formatted to 2 decimal places
        System.out.printf("Your BMI is: %.2f\n", bmi);

        // ====================================================================
        // CLASSIFICATION: Classify BMI into weight categories
        // ====================================================================
        if (bmi < 18.5) {

            // BMI less than 18.5 is classified as Underweight
            System.out.println("Classification: Underweight");

        } else if (bmi >= 18.5 && bmi <= 24.9) {

            // BMI between 18.5 and 24.9 (inclusive) is Normal
            System.out.println("Classification: Normal");

        } else if (bmi >= 25 && bmi <= 29.9) {

            // BMI between 25 and 29.9 (inclusive) is Overweight
            System.out.println("Classification: Overweight");

        } else {

            // BMI >= 30 is Obese
            System.out.println("Classification: Obese");
        }
    }
}