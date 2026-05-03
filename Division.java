/*********************************************************
 * Name: Lastazia Dickens
 * Date: 04/30/2026
 * Assignment: SDC230 Project Week 4 - Exception Handling
 * Description: Logic class for division operations.
 */

public class Division {
    
    
     //Divides two numbers but for doubles, we will manually check to trigger the exception.
     
    public double divide(double num1, double num2) throws ArithmeticException {
        if (num2 == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return num1 / num2;
    }
}
