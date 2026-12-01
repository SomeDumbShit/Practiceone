package mirea.lab23.queue;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

// задание 1, вариант "модуль": одна очередь на всю программу, все поля и методы static
// Инвариант: 0 <= size <= elements.length, 0 <= head < elements.length,
// i-й от начала элемент (0 <= i < size) лежит в elements[(head + i) % elements.length] и не равен null
public class ArrayQueueModule {
    private static Object[] elements = new Object[2];
    private static int head = 0;
    private static int size = 0;

    // Pre: element != null
    // Post: size' = size + 1, element стоит в конце, прежние элементы и их порядок не изменились
    public static void enqueue(Object element) {
        Objects.requireNonNull(element, "element == null");
        ensureCapacity(size + 1);
        elements[(head + size) % elements.length] = element;
        size++;
    }

    // Pre: size > 0
    // Post: результат - первый элемент, очередь не изменилась
    public static Object element() {
        if (size == 0) {
            throw new NoSuchElementException("Очередь пуста");
        }
        return elements[head];
    }

    // Pre: size > 0
    // Post: результат - первый элемент, он удален, size' = size - 1
    public static Object dequeue() {
        Object result = element();
        elements[head] = null;                     // убираем ссылку, чтобы объект мог удалить сборщик мусора
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    // Pre: true
    // Post: результат - число элементов, очередь не изменилась
    public static int size() {
        return size;
    }

    // Pre: true
    // Post: результат равен (size == 0), очередь не изменилась
    public static boolean isEmpty() {
        return size == 0;
    }

    // Pre: true
    // Post: size' = 0
    public static void clear() {
        Arrays.fill(elements, null);
        head = 0;
        size = 0;
    }

    // если места мало, переносим элементы по порядку в массив вдвое больше
    private static void ensureCapacity(int needed) {
        if (needed <= elements.length) {
            return;
        }
        Object[] bigger = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = elements[(head + i) % elements.length];
        }
        elements = bigger;
        head = 0;
    }
}
