package mirea.lab22;

// ошибка работы со стеком: переполнение, пустой стек, неверная позиция
public class StackException extends RuntimeException {

    public StackException(String message) {
        super(message);
    }
}
