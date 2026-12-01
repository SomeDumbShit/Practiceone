package mirea.lab23.queue;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.Random;

// тесты всех четырех реализаций очереди
public class QueueTest {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
        } else {
            failed++;
            System.out.println("ПРОВАЛ: " + name);
        }
    }

    // проверяет, что действие выбрасывает исключение нужного типа
    private static void expectThrows(String name, Class<? extends Exception> type, Runnable action) {
        try {
            action.run();
            check(name, false);
        } catch (RuntimeException e) {
            check(name, type.isInstance(e));
        }
    }

    private static void testModule() {
        ArrayQueueModule.clear();
        check("module: пустая", ArrayQueueModule.isEmpty());
        for (int i = 0; i < 10; i++) {
            ArrayQueueModule.enqueue(i);
        }
        check("module: размер", ArrayQueueModule.size() == 10);
        check("module: element", ArrayQueueModule.element().equals(0));
        for (int i = 0; i < 10; i++) {
            check("module: порядок " + i, ArrayQueueModule.dequeue().equals(i));
        }
        expectThrows("module: dequeue пустой", NoSuchElementException.class, ArrayQueueModule::dequeue);
        expectThrows("module: null", NullPointerException.class, () -> ArrayQueueModule.enqueue(null));
    }

    private static void testAdt() {
        ArrayQueueADT first = new ArrayQueueADT();
        ArrayQueueADT second = new ArrayQueueADT();
        ArrayQueueADT.enqueue(first, "a");
        ArrayQueueADT.enqueue(first, "b");
        ArrayQueueADT.enqueue(second, "x");
        check("adt: очереди независимы", ArrayQueueADT.size(first) == 2 && ArrayQueueADT.size(second) == 1);
        check("adt: element", ArrayQueueADT.element(first).equals("a"));
        check("adt: dequeue", ArrayQueueADT.dequeue(first).equals("a"));
        ArrayQueueADT.clear(first);
        check("adt: clear", ArrayQueueADT.isEmpty(first) && !ArrayQueueADT.isEmpty(second));
        expectThrows("adt: element пустой", NoSuchElementException.class, () -> ArrayQueueADT.element(first));
        expectThrows("adt: null", NullPointerException.class, () -> ArrayQueueADT.enqueue(first, null));
    }

    // случайные операции: сравниваем нашу очередь с эталонной ArrayDeque из стандартной библиотеки
    private static void testQueue(String name, Queue queue) {
        ArrayDeque<Object> sample = new ArrayDeque<>();
        Random random = new Random(1);             // одно и то же зерно - тест повторяется точно
        boolean same = true;
        for (int step = 0; step < 10000; step++) {
            if (sample.isEmpty() || random.nextInt(5) < 3) {
                queue.enqueue(step);
                sample.addLast(step);
            } else {
                same &= queue.element().equals(sample.peekFirst());
                same &= queue.dequeue().equals(sample.removeFirst());
            }
            same &= queue.size() == sample.size() && queue.isEmpty() == sample.isEmpty();
        }
        check(name + ": случайные операции", same);
        queue.clear();
        check(name + ": clear", queue.isEmpty() && queue.size() == 0);
        queue.enqueue("снова");
        check(name + ": работает после clear", queue.dequeue().equals("снова"));
        expectThrows(name + ": element пустой", NoSuchElementException.class, queue::element);
        expectThrows(name + ": dequeue пустой", NoSuchElementException.class, queue::dequeue);
        expectThrows(name + ": null", NullPointerException.class, () -> queue.enqueue(null));
    }

    public static void main(String[] args) {
        testModule();
        testAdt();
        testQueue("ArrayQueue", new ArrayQueue());
        testQueue("LinkedQueue", new LinkedQueue());
        System.out.println("Тесты очередей: пройдено " + passed + ", провалено " + failed);
    }
}
