package mirea.lab23.expression;

// задание 4: разбор методом рекурсивного спуска за один проход по строке
// выражение := слагаемое { (+|-) слагаемое }
// слагаемое := множитель { (*|/) множитель }
// множитель := - множитель | число | x | y | z | ( выражение )
public class ExpressionParser {
    private static final int MAX_DEPTH = 500;      // ограничение вложенности скобок и минусов
    private static final int MAX_OPERATIONS = 2000;    // ограничение размера дерева выражения

    private String text;
    private int pos;
    private int depth;
    private int operations;

    public TripleExpression parse(String source) {
        if (source == null) {
            throw new ParseException("Выражение не задано");
        }
        text = source;
        pos = 0;
        depth = 0;
        operations = 0;
        Expression result = parseSum();
        skipSpaces();
        if (pos < text.length()) {                 // что-то осталось: лишняя скобка или знак
            throw error("лишний символ '" + text.charAt(pos) + "'");
        }
        return result;
    }

    private Expression parseSum() {
        Expression result = parseProduct();
        while (true) {                             // цикл дает левую ассоциативность: a - b - c = (a - b) - c
            if (eat('+')) {
                result = new Add(result, parseProduct());
            } else if (eat('-')) {
                result = new Subtract(result, parseProduct());
            } else {
                return result;
            }
            countOperation();
        }
    }

    private Expression parseProduct() {
        Expression result = parseFactor();
        while (true) {
            if (eat('*')) {
                result = new Multiply(result, parseFactor());
            } else if (eat('/')) {
                result = new Divide(result, parseFactor());
            } else {
                return result;
            }
            countOperation();
        }
    }

    private Expression parseFactor() {
        skipSpaces();
        if (pos >= text.length()) {
            throw error("выражение оборвано");
        }
        char c = text.charAt(pos);
        if (isDigit(c)) {
            return parseNumber("");
        }
        if (c == 'x' || c == 'y' || c == 'z') {
            pos++;
            return new Variable(String.valueOf(c));
        }
        if (++depth > MAX_DEPTH) {
            throw error("слишком большая вложенность");
        }
        Expression result;
        if (eat('-')) {
            // минус вплотную перед цифрой - часть константы, поэтому разбирается и -2147483648
            if (pos < text.length() && isDigit(text.charAt(pos))) {
                result = parseNumber("-");
            } else {
                countOperation();
                result = new Negate(parseFactor());
            }
        } else if (eat('(')) {
            result = parseSum();
            if (!eat(')')) {
                throw error("нет закрывающей скобки");
            }
        } else {
            throw error("неожиданный символ '" + c + "'");
        }
        depth--;
        return result;
    }

    private Expression parseNumber(String sign) {
        int start = pos;
        while (pos < text.length() && isDigit(text.charAt(pos))) {
            pos++;
        }
        String number = sign + text.substring(start, pos);
        try {
            return new Const(Integer.parseInt(number));
        } catch (NumberFormatException e) {
            throw error("константа не помещается в int: " + number);
        }
    }

    // пропускает пробелы и, если дальше стоит нужный символ, "съедает" его
    private boolean eat(char expected) {
        skipSpaces();
        if (pos < text.length() && text.charAt(pos) == expected) {
            pos++;
            return true;
        }
        return false;
    }

    private void skipSpaces() {
        while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) {
            pos++;
        }
    }

    private void countOperation() {
        if (++operations > MAX_OPERATIONS) {
            throw error("слишком длинное выражение");
        }
    }

    private static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private ParseException error(String message) {
        return new ParseException("Ошибка в позиции " + (pos + 1) + ": " + message);
    }
}
