package mirea.lab23.queue;

import java.util.NoSuchElementException;
import java.util.Objects;

// задание 2: общая часть очередей - проверки и подсчет размера; хранение элементов задают наследники
// Инвариант: size >= 0 и равен числу элементов, которые хранит наследник
public abstract class AbstractQueue implements Queue {
    private int size = 0;

    @Override
    public void enqueue(Object element) {
        Objects.requireNonNull(element, "element == null");
        enqueueImpl(element);
        size++;
    }

    @Override
    public Object element() {
        if (isEmpty()) {
            throw new NoSuchElementException("Очередь пуста");
        }
        return elementImpl();
    }

    @Override
    public Object dequeue() {
        Object result = element();                 // здесь же проверяется, что очередь не пуста
        removeImpl();
        size--;
        return result;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        clearImpl();
        size = 0;
    }

    // вызывается до size++: size() еще возвращает старое значение
    protected abstract void enqueueImpl(Object element);

    // вызывается только для непустой очереди
    protected abstract Object elementImpl();

    // удаляет первый элемент; вызывается только для непустой очереди, до size--
    protected abstract void removeImpl();

    protected abstract void clearImpl();
}
