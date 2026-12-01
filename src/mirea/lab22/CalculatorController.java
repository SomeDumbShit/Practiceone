package mirea.lab22;

// MVC, контроллер: получает нажатия из представления и меняет модель
public class CalculatorController {
    private final CalculatorModel model;
    private final CalculatorView view;

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        view.addKeys(event -> handleKey(event.getActionCommand()));
    }

    private void handleKey(String key) {
        switch (key) {
            case "C":
                model.clear();
                break;
            case "←":
                model.backspace();
                break;
            case "Пробел":
                model.append(" ");
                break;
            case "(-)":
                model.append("-");                 // знак ставится перед цифрами числа
                break;
            case "=":
                calculate();
                break;
            case "+":
            case "-":
            case "*":
            case "/":
                appendOperation(key);
                break;
            default:
                model.append(key);                 // цифра или точка
        }
        view.showExpression(model.getExpression());
    }

    // знак операции сам отделяется пробелами
    private void appendOperation(String operation) {
        String text = model.getExpression();
        if (!text.isEmpty() && !text.endsWith(" ")) {
            model.append(" ");
        }
        model.append(operation + " ");
    }

    private void calculate() {
        String source = model.getExpression().trim();
        try {
            String result = model.calculate();
            view.addHistory(source + " = " + result);
        } catch (RpnException e) {
            view.showError(e.getMessage());        // выражение остается, его можно исправить
        }
    }
}
