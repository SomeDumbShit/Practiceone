package mirea.lab22;

// система тестов: обычные выражения и защита от неверных действий
public class CalculatorTest {
    private static final RpnCalculator calculator = new RpnCalculator();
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

    private static void expectValue(String expression, double expected) {
        try {
            check(expression, Math.abs(calculator.evaluate(expression) - expected) < 1e-9);
        } catch (RpnException e) {
            check(expression + " -> " + e.getMessage(), false);
        }
    }

    private static void expectError(String expression, String part) {
        try {
            calculator.evaluate(expression);
            check("нет ошибки для: " + expression, false);
        } catch (RpnException e) {
            check(expression + " -> " + e.getMessage(), e.getMessage().contains(part));
        }
    }

    // проверяет, что действие программиста вызывает StackException
    private static void expectStackError(String name, Runnable action) {
        try {
            action.run();
            check(name, false);
        } catch (StackException e) {
            check(name, true);
        }
    }

    public static void main(String[] args) {
        expectValue("2 3 +", 5);
        expectValue("2 3 * 4 5 * +", 26);
        expectValue("2 3 4 5 6 * + - /", 2.0 / (3 - (4 + 5 * 6)));
        expectValue("10 4 -", 6);
        expectValue("  7   2   / ", 3.5);
        expectValue("-3 2.5 *", -7.5);
        expectValue("42", 42);

        expectError("1 2 + *", "Невозможно выполнить POP для пустого стека");
        expectError("+", "пустого стека");
        expectError("1 2 3 +", "Не хватает знаков");
        expectError("5 0 /", "Деление на ноль");
        expectError("2 abc +", "Неизвестный символ");
        expectError("NaN 1 +", "Неизвестный символ");
        expectError("23+", "Неизвестный символ");
        expectError("   ", "пустое");
        expectError(null, "пустое");
        expectError("1 ".repeat(101), "переполнен");
        expectError("9".repeat(400), "Слишком большое");
        expectError("1" + "0".repeat(200) + " 1" + "0".repeat(200) + " *", "Переполнение");

        ArrayStack stack = new ArrayStack(2);
        expectStackError("размер 0", () -> new ArrayStack(0));
        expectStackError("pop пустого", stack::pop);
        stack.push(1);
        stack.push(2);
        check("isFull и count", stack.isFull() && stack.count() == 2);
        expectStackError("push в полный", () -> stack.push(3));
        expectStackError("peek(-1)", () -> stack.peek(-1));
        expectStackError("change(2)", () -> stack.change(2, 0));
        stack.change(0, 9);
        check("change и peek", stack.peek(0) == 9);
        check("display", stack.display().equals("[9.0, 2.0]"));
        check("порядок LIFO", stack.pop() == 2 && stack.pop() == 9 && stack.isEmpty());

        CalculatorModel model = new CalculatorModel();
        model.append("2 3 +x");
        model.backspace();
        try {
            check("модель: результат", model.calculate().equals("5"));
        } catch (RpnException e) {
            check("модель: " + e.getMessage(), false);
        }
        model.clear();
        model.backspace();
        check("модель: очистка", model.getExpression().isEmpty());

        System.out.println("Тесты ПР22: пройдено " + passed + ", провалено " + failed);
    }
}
