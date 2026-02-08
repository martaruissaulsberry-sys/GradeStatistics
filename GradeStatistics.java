import java.util.Scanner;

public class GradeStatistics {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double totalSum = 0.0;
        double maxGrade = Double.NEGATIVE_INFINITY;
        double minGrade = Double.POSITIVE_INFINITY;
        int numGrades = 10;

        System.out.println("Please enter " + numGrades + " grades:");

        // For-loop to capture exactly 10 inputs
        for (int i = 1; i <= numGrades; i++) {
            System.out.print("Enter grade " + i + ": ");
            
            // Validate that input is a double
            while (!input.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                System.out.print("Enter grade " + i + ": ");
                input.next(); // Clear invalid input
            }
            
            double grade = input.nextDouble();

            // Accumulate total and update extremes
            totalSum += grade;
            if (grade > maxGrade) {
                maxGrade = grade;
            }
            if (grade < minGrade) {
                minGrade = grade;
            }
        }

        // Calculate and display results
        double average = totalSum / numGrades;

        System.out.println("\n--- Grade Statistics ---");
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Maximum: %.2f%n", maxGrade);
        System.out.printf("Minimum: %.2f%n", minGrade);
        
        input.close();
    }
}