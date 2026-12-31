# calculator

A simple command-line calculator in Java that can add, subtract, multiply, divide, take remainders and raise to powers.

## Requirements

- Java 17+
- Maven 3.8+

## Build and test

```bash
mvn verify
```

## Run

```bash
mvn package
java -jar target/calculator-1.0.0-SNAPSHOT.jar
```

Type one expression per line. Spaces around the operator are optional:

```
3 + 4
7
5/2
2.5
-2*-3
6
7 % 3
1
2 ^ 10
1024
1 / 0
Error: Cannot divide by zero
10 ^ 400
Error: Result is too large
quit
```

Supported operators: `+`, `-`, `*` (or `x`), `/`, `%` (remainder, with the sign of the left number) and `^` (power).
Results that are undefined (such as `-8 ^ 0.5`) or too large to represent are reported as errors.

## Project layout

- `src/main/java/calculator/Calculator.java` – the arithmetic
- `src/main/java/calculator/CalculatorApp.java` – the command-line interface
- `src/test/java/calculator/` – JUnit 5 tests

CI runs `mvn -B verify` on Java 17 for every push to `master` and every pull request.
