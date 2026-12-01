package mirea.lab23.expression;

// ошибка вычисления; сообщение: "division by zero" или "overflow"
public class EvaluationException extends RuntimeException {

    public EvaluationException(String message) {
        super(message);
    }
}
