package mirea.lab23.queue;

import java.util.Arrays;

// задания 1-2: вариант "класс" - циклическая очередь на массиве, ссылка на объект передается неявно (this)
// Инвариант: 0 <= head < elements.length, size() <= elements.length,
// i-й от начала элемент лежит в elements[(head + i) % elements.length]
public class ArrayQueue extends AbstractQueue {
    private Object[] elements = new Object[2];
    private int head = 0;

    @Override
    protected void enqueueImpl(Object element) {
        if (size() == elements.length) {
            grow();
        }
        elements[(head + size()) % elements.length] = element;
    }

    @Override
    protected Object elementImpl() {
        return elements[head];
    }

    @Override
    protected void removeImpl() {
        elements[head] = null;
        head = (head + 1) % elements.length;       // после последней ячейки снова идет нулевая
    }

    @Override
    protected void clearImpl() {
        Arrays.fill(elements, null);
        head = 0;
    }

    private void grow() {
        Object[] bigger = new Object[elements.length * 2];
        for (int i = 0; i < size(); i++) {
            bigger[i] = elements[(head + i) % elements.length];
        }
        elements = bigger;
        head = 0;
    }
}
