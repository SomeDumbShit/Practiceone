package mirea.lab22;

// проверяемое исключение: пользователь ввел неправильное выражение
public class RpnException extends Exception {

    public RpnException(String message) {
        super(message);
    }

    public RpnException(String message, Throwable cause) {
        super(message, cause);
    }
}
