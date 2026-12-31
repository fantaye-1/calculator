package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class CalculatorAppTest {

    private final CalculatorApp app = new CalculatorApp();

    @Test
    void evaluatesExpressions() {
        assertEquals("7", app.evaluate("3 + 4"));
        assertEquals("2.5", app.evaluate("  5   /  2 "));
        assertEquals("-6", app.evaluate("-2 x 3"));
    }

    @Test
    void evaluatesExpressionsWithoutSpaces() {
        assertEquals("7", app.evaluate("3+4"));
        assertEquals("-1", app.evaluate("3-4"));
        assertEquals("6", app.evaluate("-2*-3"));
        assertEquals("12", app.evaluate("3x4"));
        assertEquals("2.5", app.evaluate("5/2"));
        assertEquals("0.75", app.evaluate(".5 + .25"));
        assertEquals("1500", app.evaluate("1.5e3*1"));
        assertEquals("100001", app.evaluate("1e+5+1"));
        assertEquals("Error: Cannot divide by zero", app.evaluate("1/0"));
    }

    @Test
    void evaluatesRemainderAndPower() {
        assertEquals("1", app.evaluate("7 % 3"));
        assertEquals("-1", app.evaluate("-7%3"));
        assertEquals("1024", app.evaluate("2 ^ 10"));
        assertEquals("0.5", app.evaluate("2^-1"));
        assertEquals("Error: Cannot divide by zero", app.evaluate("5 % 0"));
        assertEquals("Error: Result is undefined", app.evaluate("-8 ^ 0.5"));
        assertEquals("Error: Result is too large", app.evaluate("10^400"));
    }

    @Test
    void rejectsNumbersThatAreNotPlainDecimals() {
        assertEquals("Error: not a number", app.evaluate("NaN + 1"));
        assertEquals("Error: not a number", app.evaluate("Infinity - 1"));
        assertEquals("Error: not a number", app.evaluate("1d + 1"));
        assertEquals("Error: not a number", app.evaluate("0x10 + 1"));
    }

    @Test
    void reportsErrorsInsteadOfCrashing() {
        assertEquals("Error: Cannot divide by zero", app.evaluate("1 / 0"));
        assertEquals("Error: not a number", app.evaluate("a + 1"));
        assertEquals("Error: Unknown operator: &", app.evaluate("1 & 2"));
        assertTrue(app.evaluate("1 +").startsWith("Error: expected"));
        assertTrue(app.evaluate("1+").startsWith("Error: expected"));
        assertTrue(app.evaluate("1+2+3").startsWith("Error: expected"));
    }

    @Test
    void runReadsLinesUntilQuit() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true, StandardCharsets.UTF_8);

        app.run(new StringReader("2 * 3\n\nquit\n10 - 1\n"), out);

        String[] lines = bytes.toString(StandardCharsets.UTF_8).split("\\R");
        assertEquals(2, lines.length);
        assertEquals("6", lines[1]);
    }
}
