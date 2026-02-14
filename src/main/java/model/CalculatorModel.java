package model;

/**
 * CalculatorModel is the business logic component of the SOAP Calculator
 * application.
 * It provides basic arithmetic operations: addition, subtraction,
 * multiplication, and division.
 */
public class CalculatorModel {

    /**
     * Adds two numbers.
     * 
     * @param a the first number
     * @param b the second number
     * @return the sum of a and b
     */
    public double add(double a, double b) {
        return (a + b);
    }

    /**
     * Subtracts the second number from the first.
     * 
     * @param a the first number
     * @param b the second number
     * @return the difference of a and b
     */
    public double sub(double a, double b) {
        return (a - b);
    }

    /**
     * Multiplies two numbers.
     * 
     * @param a the first number
     * @param b the second number
     * @return the product of a and b
     */
    public double mul(double a, double b) {
        return (a * b);
    }

    /**
     * Divides the first number by the second.
     * 
     * @param a the numerator
     * @param b the denominator
     * @return the result of division
     * @throws ArithmeticException if b is 0.
     */
    public double div(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return (a / b);
    }
}