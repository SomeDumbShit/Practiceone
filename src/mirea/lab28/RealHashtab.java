package mirea.lab28;

import java.util.Arrays;

// задание 3: хеш-таблица с вещественными ключами и цепочками
// хеш-функция как в Sedgewick: ключ из [0, 1) умножается на размер таблицы M и округляется вниз;
// здесь ключи могут лежать в любом заданном промежутке [min, max): сначала ключ приводится к [0, 1)
// Инвариант: min < max, обе границы конечны; все ключи в таблице лежат в [min, max);
// в цепочке table[i] только ключи с hash(key) == i; ключи не повторяются; size - общее число узлов
public class RealHashtab<V> {

    private static class Node<V> {
        private final double key;
        private V value;
        private Node<V> next;

        private Node(double key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final Node<V>[] table;
    private final double min;
    private final double max;
    private int size;

    // ключи из промежутка [0, 1), как в примере Sedgewick
    public RealHashtab(int capacity) {
        this(capacity, 0.0, 1.0);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})   // создать массив обобщенного типа можно только так
    public RealHashtab(int capacity, double min, double max) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Размер таблицы должен быть больше нуля");
        }
        if (!Double.isFinite(min) || !Double.isFinite(max) || !Double.isFinite(max - min) || min >= max) {
            throw new IllegalArgumentException("Нужны конечные границы, причем min < max");
        }
        this.table = (Node<V>[]) new Node[capacity];
        this.min = min;
        this.max = max;
    }

    // Pre: min <= key < max
    // Post: 0 <= результат < размер таблицы; равные ключи дают равный результат
    public int hash(double key) {
        checkKey(key);
        double fraction = (key - min) / (max - min);       // число из [0, 1)
        int index = (int) (fraction * table.length);       // умножаем на M и отбрасываем дробную часть
        return Math.min(index, table.length - 1);          // страховка от округления: индекс M недопустим
    }

    // Pre: min <= key < max
    // Post: пара (key, value) есть в таблице; результат - прежнее значение этого ключа или null
    public V put(double key, V value) {
        int index = hash(key);
        Node<V> node = find(index, key);
        if (node != null) {
            V old = node.value;
            node.value = value;
            return old;
        }
        Node<V> created = new Node<>(key, value);
        created.next = table[index];
        table[index] = created;
        size++;
        return null;
    }

    // Pre: min <= key < max
    // Post: результат - значение ключа или null, если ключа нет
    public V get(double key) {
        Node<V> node = find(hash(key), key);
        return node == null ? null : node.value;
    }

    public boolean containsKey(double key) {
        return find(hash(key), key) != null;
    }

    // Pre: min <= key < max
    // Post: ключа в таблице нет; результат - удаленное значение или null, если ключа не было
    public V remove(double key) {
        int index = hash(key);
        Node<V> previous = null;
        for (Node<V> node = table[index]; node != null; node = node.next) {
            if (node.key == key) {
                if (previous == null) {
                    table[index] = node.next;
                } else {
                    previous.next = node.next;
                }
                size--;
                return node.value;
            }
            previous = node;
        }
        return null;
    }

    public int size() {
        return size;
    }

    // число ключей в каждой корзине
    public int[] bucketSizes() {
        int[] sizes = new int[table.length];
        for (int i = 0; i < table.length; i++) {
            for (Node<V> node = table[i]; node != null; node = node.next) {
                sizes[i]++;
            }
        }
        return sizes;
    }

    // ключи сравниваются через ==, то есть точно: 0.1 + 0.2 и 0.3 - разные ключи
    private Node<V> find(int index, double key) {
        for (Node<V> node = table[index]; node != null; node = node.next) {
            if (node.key == key) {
                return node;
            }
        }
        return null;
    }

    private void checkKey(double key) {
        if (Double.isNaN(key) || key < min || key >= max) {
            throw new IllegalArgumentException("Ключ " + key + " вне промежутка [" + min + ", " + max + ")");
        }
    }

    @Override
    public String toString() {
        return "RealHashtab{size=" + size + ", корзины=" + Arrays.toString(bucketSizes()) + '}';
    }
}
