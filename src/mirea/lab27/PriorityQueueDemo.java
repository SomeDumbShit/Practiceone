package mirea.lab27;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

// задание 4: очередь с приоритетом из 10 элементов, созданная из множества Set
public class PriorityQueueDemo {

    // вынимает из очереди несколько элементов с самым высоким приоритетом
    private static void pollSeveral(PriorityQueue<Integer> queue, int count) {
        System.out.println("Первый элемент (peek, не удаляется): " + queue.peek());
        for (int i = 0; i < count; i++) {
            System.out.println("poll: " + queue.poll());
        }
        System.out.println("Осталось элементов: " + queue.size());
    }

    public static void main(String[] args) {
        // в множестве нет повторов, поэтому в очереди будет ровно 10 разных чисел
        Set<Integer> numbers = new HashSet<>(Arrays.asList(42, 7, 19, 3, 88, 25, 61, 14, 50, 9));

        System.out.println("Приоритет - меньшее число (порядок по умолчанию)");
        PriorityQueue<Integer> queue = new PriorityQueue<>(numbers);
        System.out.println("Элементов в очереди: " + queue.size());
        pollSeveral(queue, 3);

        System.out.println("Приоритет - большее число (свой компаратор)");
        PriorityQueue<Integer> reversed = new PriorityQueue<>(Comparator.reverseOrder());
        reversed.addAll(numbers);
        pollSeveral(reversed, 3);
    }
}
