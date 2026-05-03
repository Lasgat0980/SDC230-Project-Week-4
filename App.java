/*********************************************************
 * Name: Lastazia Dickens
 * Date: 04/30/2026
 * Assignment: SDC230 Project Week 4 - Exception Handling
 * Description: Main application with exception 
 * handling for user input and arithmetic errors.
 */
import java.util.Scanner;
import java.util.InputMismatchException;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Division div = new Division();
        boolean running = true;

        //Print a header line
        System.out.println("Project Week 4 - Exception Handling - Lastazia Dickens");
        System.out.println();

        //Welcome Message and Instructions To Proceed 
        System.out.println("WELCOME TO THE DICKENS MATH-PRO v4.0");
        System.out.println("Enter numbers to divide, or type 0 at the main prompt to quit this program.");
        System.out.println();

        while (running) {
            try {
                System.out.println("DIVISION OPTION (Enter 111 to quit or any other number to continue):");
                int choice = input.nextInt();
                
                if (choice == 111) {
                    running = false;
                    break;
                }

                // Allows user to enter the first number 
                System.out.print("Enter first number (dividend): ");
                double n1 = input.nextDouble();

                // Allows user to enter the second number
                System.out.print("Enter second number (divisor): ");
                double n2 = input.nextDouble();

                // Performs division
                double result = div.divide(n1, n2);
                System.out.printf("The result of %.3f / %.3f is: %.3f%n%n", n1, n2, result);

            } catch (ArithmeticException e) {
                // Error message if second number is zero
                System.out.println("MATHEMATICAL ERROR: " + e.getMessage());
                System.out.println("Please enter a non-zero divisor.\n");
            } catch (InputMismatchException e) {
                // Handles letters and symbols input
                System.out.println("INPUT ERROR: You must enter a valid number.");
                input.next(); //Clears the bad data from the scanner
                System.out.println("Please re-enter your input.\n");
            }
        }

        // 3. Closing Message 
        System.out.println("\nThank you for using the Dickens Math-Pro!");
        System.out.println("Division System Terminated. Goodbye!");
        input.close();
    }
}
