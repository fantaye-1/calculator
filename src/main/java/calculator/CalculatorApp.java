package calculator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Command-line calculator. Type expressions like {@code 12 / 4} or {@code 12/4},
 * one per line. Type {@code quit} to exit.
 */
public class CalculatorApp {

    private static final String NUMBER = "[+-]?(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?";

    /** "number operator number" with or without spaces, e.g. {@code 3+4} or {@code -2*-3}. */
    private static final Pattern EXPRESSION =
            Pattern.compile("(" + NUMBER + ")\\s*([-+*/x%^])\\s*(" + NUMBER + ")");

    private final Calculator calculator = new Calculator();

    public static void main(String[] args) throws IOException {
        new CalculatorApp().run(new InputStreamReader(System.in, StandardCharsets.UTF_8), System.out);
    }

    void run(Reader input, PrintStream out) throws IOException {
        out.println("Enter an expression like: 3 + 4   (operators: + - * x / % ^, 'quit' to exit)");
        BufferedReader reader = new BufferedReader(input);
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("quit") || line.equalsIgnoreCase("exit")) {
                break;
            }
            out.println(evaluate(line));
        }
    }

    /** Evaluates one "number operator number" line and returns the result or an error message. */
    String evaluate(String line) {
        String trimmed = line.trim();
        Matcher m = EXPRESSION.matcher(trimmed);
        String[] parts = m.matches()
                ? new String[] {m.group(1), m.group(2), m.group(3)}
                : trimmed.split("\\s+");
        if (parts.length != 3) {
            return "Error: expected <number> <operator> <number>, e.g. 3 + 4";
        }
        try {
            double a = parseNumber(parts[0]);
            double b = parseNumber(parts[2]);
            return format(calculator.calculate(a, parts[1], b));
        } catch (NumberFormatException e) {
            return "Error: not a number";
        } catch (ArithmeticException | IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    /**
     * Parses a plain decimal number. Rejects the extra forms {@link Double#parseDouble}
     * accepts but a calculator user doesn't mean, such as {@code NaN}, {@code Infinity},
     * {@code 1d} or hex.
     */
    static double parseNumber(String text) {
        if (!text.matches(NUMBER)) {
            throw new NumberFormatException(text);
        }
        return Double.parseDouble(text);
    }

    /** Prints whole numbers without a trailing ".0". */
    static String format(double value) {
        if (value == Math.rint(value) && !Double.isInfinite(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
