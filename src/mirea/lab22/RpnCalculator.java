package mirea.lab22;

// задание 1: вычисление выражения в обратной польской записи
public class RpnCalculator {
    private static final int CAPACITY = 100;

    public double evaluate(String expression) throws RpnException {
        if (expression == null || expression.isBlank()) {
            throw new RpnException("Выражение пустое");
        }
        ArrayStack stack = new ArrayStack(CAPACITY);       // новый стек на каждое выражение
        try {
            for (String token : expression.trim().split("\\s+")) {
                processToken(stack, token);
            }
            double result = stack.pop();
            if (!stack.isEmpty()) {
                throw new RpnException("Не хватает знаков операций: в стеке остались числа");
            }
            return result;
        } catch (StackException e) {
            throw new RpnException(e.getMessage(), e);     // ошибку стека превращаем в ошибку выражения
        }
    }

    private void processToken(ArrayStack stack, String token) throws RpnException {
        switch (token) {
            case "+":
            case "-":
            case "*":
            case "/":
                double b = stack.pop();                    // первым снимается правый операнд
                double a = stack.pop();                    // вторым - левый
                stack.push(apply(token, a, b));
                break;
            default:
                stack.push(parseNumber(token));
        }
    }

    private double apply(String operation, double a, double b) throws RpnException {
        if (operation.equals("/") && b == 0) {
            throw new RpnException("Деление на ноль");
        }
        double result;
        switch (operation) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            default:
                result = a / b;
        }
        if (!Double.isFinite(result)) {
            throw new RpnException("Переполнение: результат слишком большой");
        }
        return result;
    }

    private double parseNumber(String token) throws RpnException {
        // только обычная запись: -12 или 3.5; строки NaN, Infinity и 1e5 не принимаются
        if (!token.matches("-?\\d+(\\.\\d+)?")) {
            throw new RpnException("Неизвестный символ: " + token);
        }
        double value = Double.parseDouble(token);
        if (!Double.isFinite(value)) {
            throw new RpnException("Слишком большое число");
        }
        return value;
    }

    // целый результат печатается без ".0"
    public static String format(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
