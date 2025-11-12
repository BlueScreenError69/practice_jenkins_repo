import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        double num1, num2;
        double result;
        char operator;

        // Ask user for the first number
        System.out.print("Enter first number: ");
        num1 = scanner.nextDouble();

        // Ask user for the operator
        System.out.print("Enter an operator (+, -, *, /): ");
        operator = scanner.next().charAt(0);

        // Ask user for the second number
        System.out.print("Enter second number: ");
        num2 = scanner.nextDouble();

        // Use a switch statement to perform the calculation
        switch (operator) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                // Check for division by zero
                if (num2 == 0) {
                    System.out.println("Error: Cannot divide by zero.");
                    return; // Exit the program
                }
                result = num1 / num2;
                break;

            // If the operator is not one of the above
            default:
                System.out.println("Error: Invalid operator.");
                return; // Exit the program
        }

        // Print the result
        System.out.println("The result is: " + result);

        // Close the scanner
        scanner.close();
    }
}
