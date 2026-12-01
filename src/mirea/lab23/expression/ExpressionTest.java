package mirea.lab23.expression;

// тесты заданий 3 и 4
public class ExpressionTest {
    private static final ExpressionParser parser = new ExpressionParser();
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
        } else {
            failed++;
            System.out.println("ПРОВАЛ: " + name);
        }
    }

    private static void expectValue(String source, int expected) {
        try {
            check(source, parser.parse(source).evaluate(5, 3, 2) == expected);
        } catch (ParseException | EvaluationException e) {
            check(source + " -> " + e.getMessage(), false);
        }
    }

    private static void expectEvaluationError(String source, String message) {
        try {
            parser.parse(source).evaluate(5, 3, 2);
            check(source, false);
        } catch (EvaluationException e) {
            check(source, e.getMessage().equals(message));
        }
    }

    private static void expectParseError(String source) {
        try {
            parser.parse(source);
            check("нет ошибки разбора: " + source, false);
        } catch (ParseException e) {
            check(source, true);
        }
    }

    public static void main(String[] args) {
        Expression example = new Subtract(new Multiply(new Const(2), new Variable("x")), new Const(3));
        check("пример из задания 3", example.evaluate(5) == 7);

        expectValue("x * (y - 2)*z + 1", 11);
        expectValue("10 - 4 - 3", 3);
        expectValue("100 / x / 2", 10);
        expectValue("2 + 3 * 4", 14);
        expectValue("-x * -(y + z)", 25);
        expectValue("- - 7", 7);
        expectValue("  ( ( x ) )  ", 5);
        expectValue("-2147483648", Integer.MIN_VALUE);

        expectEvaluationError("1 / (x - 5)", "division by zero");
        expectEvaluationError("2147483647 + 1", "overflow");
        expectEvaluationError("-2147483648 - 1", "overflow");
        expectEvaluationError("100000 * 100000", "overflow");
        expectEvaluationError("-2147483648 / -1", "overflow");
        expectEvaluationError("-(-2147483648)", "overflow");

        expectParseError(null);
        expectParseError("");
        expectParseError("1 +");
        expectParseError("(1 + 2");
        expectParseError("1 + 2)");
        expectParseError("10 20");
        expectParseError("2147483648");
        expectParseError("a + 1");
        expectParseError("(".repeat(100000));
        expectParseError("-".repeat(100000) + "x");
        expectParseError("x" + "+x".repeat(100000));

        System.out.println("Тесты выражений: пройдено " + passed + ", провалено " + failed);
    }
}
