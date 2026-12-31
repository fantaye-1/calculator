package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(7, calculator.add(3, 4));
        assertEquals(-1.5, calculator.add(-2, 0.5));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(-1, calculator.subtract(3, 4));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(12, calculator.multiply(3, 4));
        assertEquals(0, calculator.multiply(5, 0));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    void divisionByZeroThrows() {
        ArithmeticException e = assertThrows(ArithmeticException.class, () -> calculator.divide(1, 0));
        assertEquals("Cannot divide by zero", e.getMessage());
    }

    @Test
    void calculateDispatchesOnOperator() {
        assertEquals(7, calculator.calculate(3, "+", 4));
        assertEquals(-1, calculator.calculate(3, "-", 4));
        assertEquals(12, calculator.calculate(3, "*", 4));
        assertEquals(12, calculator.calculate(3, "x", 4));
        assertEquals(0.75, calculator.calculate(3, "/", 4));
        assertEquals(3, calculator.calculate(7, "%", 4));
        assertEquals(81, calculator.calculate(3, "^", 4));
    }

    @Test
    void remainderKeepsTheSignOfTheDividend() {
        assertEquals(1, calculator.remainder(7, 3));
        assertEquals(-1, calculator.remainder(-7, 3));
        assertEquals(1.5, calculator.remainder(5.5, 2));
    }

    @Test
    void remainderByZeroThrows() {
        ArithmeticException e = assertThrows(ArithmeticException.class, () -> calculator.remainder(1, 0));
        assertEquals("Cannot divide by zero", e.getMessage());
    }

    @Test
    void raisesToAPower() {
        assertEquals(1024, calculator.power(2, 10));
        assertEquals(0.5, calculator.power(2, -1));
        assertEquals(3, calculator.power(9, 0.5));
        assertEquals(1, calculator.power(5, 0));
    }

    @Test
    void undefinedOrOverflowingResultsThrow() {
        ArithmeticException undefined =
                assertThrows(ArithmeticException.class, () -> calculator.calculate(-8, "^", 0.5));
        assertEquals("Result is undefined", undefined.getMessage());

        ArithmeticException tooLarge =
                assertThrows(ArithmeticException.class, () -> calculator.calculate(10, "^", 400));
        assertEquals("Result is too large", tooLarge.getMessage());
        assertThrows(ArithmeticException.class, () -> calculator.calculate(1e308, "*", 10));
    }

    @Test
    void unknownOperatorThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(3, "&", 4));
    }
}
