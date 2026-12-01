package mirea.lab23.queue;

// задание 2: очередь на связном списке
// Инвариант: если очередь пуста, то head == null и tail == null; иначе head - первый узел,
// tail - последний, от head по ссылкам next за size() - 1 шагов достигается tail, tail.next == null
public class LinkedQueue extends AbstractQueue {
    private Node head;
    private Node tail;

    // узел списка: значение и ссылка на следующий узел
    private static class Node {
        private final Object value;
        private Node next;

        private Node(Object value) {
            this.value = value;
        }
    }

    @Override
    protected void enqueueImpl(Object element) {
        Node node = new Node(element);
        if (tail == null) {
            head = node;                           // первый элемент - он и начало, и конец
        } else {
            tail.next = node;
        }
        tail = node;
    }

    @Override
    protected Object elementImpl() {
        return head.value;
    }

    @Override
    protected void removeImpl() {
        head = head.next;
        if (head == null) {
            tail = null;
        }
    }

    @Override
    protected void clearImpl() {
        head = null;
        tail = null;
    }
}
