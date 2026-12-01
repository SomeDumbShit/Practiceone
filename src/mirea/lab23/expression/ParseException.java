package mirea.lab23.expression;

// ошибка разбора строки с выражением
public class ParseException extends RuntimeException {

    public ParseException(String message) {
        super(message);
    }
}
