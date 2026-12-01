package mirea.lab23.queue;

// задание 2: интерфейс очереди и его контракт (FIFO: первым пришел - первым ушел)
// Обозначения: n - число элементов, a[0] - начало очереди, a[n-1] - конец
public interface Queue {

    // Pre: element != null
    // Post: n' = n + 1, a'[n] = element, остальные элементы не изменились
    void enqueue(Object element);

    // Pre: n > 0
    // Post: результат = a[0], очередь не изменилась
    Object element();

    // Pre: n > 0
    // Post: результат = a[0], n' = n - 1, a'[i] = a[i + 1]
    Object dequeue();

    // Post: результат = n, очередь не изменилась
    int size();

    // Post: результат = (n == 0), очередь не изменилась
    boolean isEmpty();

    // Post: n' = 0
    void clear();
}
