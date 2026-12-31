package calculator;

/** Basic arithmetic: add, subtract, multiply, divide, remainder and power. */
public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    /** @throws ArithmeticException if {@code b} is zero */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    /**
     * Remainder of {@code a / b}, with the sign of {@code a} (like Java's {@code %}).
     *
     * @throws ArithmeticException if {@code b} is zero
     */
    public double remainder(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a % b;
    }

    /** {@code a} raised to the power {@code b}. */
    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    /**
     * Applies one of {@code + - * x / % ^} to the two operands.
     *
     * @throws IllegalArgumentException if the operator is not supported
     * @throws ArithmeticException if the result is undefined (e.g. {@code (-8) ^ 0.5})
     *         or too large to represent
     */
    public double calculate(double a, String operator, double b) {
        double result = apply(a, operator, b);
        if (Double.isNaN(result)) {
            throw new ArithmeticException("Result is undefined");
        }
        if (Double.isInfinite(result)) {
            throw new ArithmeticException("Result is too large");
        }
        return result;
    }

    private double apply(double a, String operator, double b) {
        switch (operator) {
            case "+":
                return add(a, b);
            case "-":
                return subtract(a, b);
            case "*":
            case "x":
                return multiply(a, b);
            case "/":
                return divide(a, b);
            case "%":
                return remainder(a, b);
            case "^":
                return power(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }
}
