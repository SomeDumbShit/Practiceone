package mirea.lab22;

// MVC, модель: хранит набранное выражение и считает его; про окна и кнопки ничего не знает
public class CalculatorModel {
    private final RpnCalculator calculator = new RpnCalculator();
    private final StringBuilder expression = new StringBuilder();

    public void append(String text) {
        expression.append(text);
    }

    public void backspace() {
        if (expression.length() > 0) {
            expression.deleteCharAt(expression.length() - 1);
        }
    }

    public void clear() {
        expression.setLength(0);
    }

    public String getExpression() {
        return expression.toString();
    }

    // вычисляет выражение; при успехе результат становится началом следующего выражения
    public String calculate() throws RpnException {
        String result = RpnCalculator.format(calculator.evaluate(getExpression()));
        clear();
        append(result + " ");                      // пробел отделяет результат от следующего числа
        return result;
    }
}
