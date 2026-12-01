package mirea.lab22;

import java.util.Arrays;

// стек на массиве (LIFO); инвариант: -1 <= sp < data.length, элементы лежат в data[0..sp]
public class ArrayStack {
    private final double[] data;
    private int sp = -1;                           // указатель на вершину; -1 - стек пуст

    public ArrayStack(int capacity) {
        if (capacity <= 0) {
            throw new StackException("Размер стека должен быть больше нуля");
        }
        data = new double[capacity];
    }

    public void push(double value) {
        if (isFull()) {
            throw new StackException("Невозможно выполнить PUSH: стек переполнен");
        }
        data[++sp] = value;                        // сначала сдвигаем вершину, потом записываем
    }

    public double pop() {
        if (isEmpty()) {
            throw new StackException("Невозможно выполнить POP для пустого стека");
        }
        return data[sp--];                         // сначала берем значение, потом опускаем вершину
    }

    // элемент в заданной позиции: 0 - дно стека, count() - 1 - вершина
    public double peek(int position) {
        checkPosition(position);
        return data[position];
    }

    public void change(int position, double value) {
        checkPosition(position);
        data[position] = value;
    }

    public int count() {
        return sp + 1;
    }

    public boolean isEmpty() {
        return sp == -1;
    }

    public boolean isFull() {
        return sp == data.length - 1;
    }

    // все элементы от дна к вершине
    public String display() {
        return Arrays.toString(Arrays.copyOf(data, count()));
    }

    private void checkPosition(int position) {
        if (position < 0 || position > sp) {
            throw new StackException("Нет элемента в позиции " + position);
        }
    }
}
