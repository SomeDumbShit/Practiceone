package mirea.lab23.queue;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

// задание 1, вариант "АТД": очередей может быть много, ссылка на очередь передается в метод явно
// Инвариант: 0 <= size <= elements.length, 0 <= head < elements.length,
// i-й от начала элемент (0 <= i < size) лежит в elements[(head + i) % elements.length] и не равен null
public class ArrayQueueADT {
    private Object[] elements = new Object[2];
    private int head = 0;
    private int size = 0;

    // Pre: queue != null && element != null
    // Post: size' = size + 1, element стоит в конце, прежние элементы и их порядок не изменились
    public static void enqueue(ArrayQueueADT queue, Object element) {
        Objects.requireNonNull(element, "element == null");
        ensureCapacity(queue, queue.size + 1);
        queue.elements[(queue.head + queue.size) % queue.elements.length] = element;
        queue.size++;
    }

    // Pre: queue != null && size > 0
    // Post: результат - первый элемент, очередь не изменилась
    public static Object element(ArrayQueueADT queue) {
        if (queue.size == 0) {
            throw new NoSuchElementException("Очередь пуста");
        }
        return queue.elements[queue.head];
    }

    // Pre: queue != null && size > 0
    // Post: результат - первый элемент, он удален, size' = size - 1
    public static Object dequeue(ArrayQueueADT queue) {
        Object result = element(queue);
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return result;
    }

    // Pre: queue != null
    // Post: результат - число элементов, очередь не изменилась
    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }

    // Pre: queue != null
    // Post: результат равен (size == 0), очередь не изменилась
    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }

    // Pre: queue != null
    // Post: size' = 0
    public static void clear(ArrayQueueADT queue) {
        Arrays.fill(queue.elements, null);
        queue.head = 0;
        queue.size = 0;
    }

    private static void ensureCapacity(ArrayQueueADT queue, int needed) {
        if (needed <= queue.elements.length) {
            return;
        }
        Object[] bigger = new Object[queue.elements.length * 2];
        for (int i = 0; i < queue.size; i++) {
            bigger[i] = queue.elements[(queue.head + i) % queue.elements.length];
        }
        queue.elements = bigger;
        queue.head = 0;
    }
}
