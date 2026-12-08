package mirea.lab27;

import java.util.Arrays;

// задание 1: словарь на хеш-таблице; коллизии решаются цепочками (метод цепочек)
// ключ - строка, значение - целое число
// Инвариант: table.length > 0; в цепочке table[i] лежат только ключи, у которых hashtabHash(key) == i;
// ключи в таблице не повторяются; size равно общему числу узлов во всех цепочках
public final class Hashtab {
    private static final int HASH_MUL = 31;        // множитель хеш-функции, так же считает String.hashCode()

    // узел односвязного списка (цепочки): пара "ключ - значение" и ссылка на следующий узел
    public static class Listnode {
        private final String key;
        private int value;
        private Listnode next;

        private Listnode(String key, int value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() {
            return key;
        }

        public int getValue() {
            return value;
        }
    }

    private final Listnode[] table;                // массив "корзин": в каждой хранится начало своей цепочки
    private int size;

    public Hashtab(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Размер таблицы должен быть больше нуля");
        }
        table = new Listnode[capacity];
        hashtabInit();
    }

    // Post: таблица пуста
    public void hashtabInit() {
        Arrays.fill(table, null);
        size = 0;
    }

    // Pre: key != null
    // Post: результат - номер корзины, 0 <= результат < table.length; равные ключи дают равный результат
    public int hashtabHash(String key) {
        checkKey(key);
        long hash = 0;                             // long нужен, чтобы посчитать как беззнаковое 32-битное число
        for (int i = 0; i < key.length(); i++) {
            hash = (hash * HASH_MUL + key.charAt(i)) & 0xFFFFFFFFL;   // оставляем младшие 32 бита
        }
        return (int) (hash % table.length);
    }

    // Pre: key != null
    // Post: пара (key, value) есть в таблице; если ключа не было, size' = size + 1, иначе только заменено значение;
    // результат true, если ключ новый
    public boolean hashtabAdd(String key, int value) {
        int index = hashtabHash(key);
        Listnode node = find(index, key);
        if (node != null) {
            node.value = value;                    // ключ уже есть: словарь хранит одно значение на ключ
            return false;
        }
        Listnode created = new Listnode(key, value);
        created.next = table[index];               // новый узел ставим в начало цепочки
        table[index] = created;
        size++;
        return true;
    }

    // Pre: key != null
    // Post: результат - узел с этим ключом или null, если ключа нет; таблица не изменилась
    public Listnode hashtabLookup(String key) {
        return find(hashtabHash(key), key);
    }

    // Pre: key != null
    // Post: ключа в таблице нет; если он был, size' = size - 1 и результат true, иначе таблица не изменилась
    public boolean hashtabDelete(String key) {
        int index = hashtabHash(key);
        Listnode previous = null;
        for (Listnode node = table[index]; node != null; node = node.next) {
            if (node.key.equals(key)) {
                if (previous == null) {
                    table[index] = node.next;      // удаляем первый узел цепочки
                } else {
                    previous.next = node.next;     // перешагиваем через удаляемый узел
                }
                size--;
                return true;
            }
            previous = node;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return table.length;
    }

    // число узлов в цепочке указанной корзины
    public int chainLength(int index) {
        if (index < 0 || index >= table.length) {
            throw new IndexOutOfBoundsException("Нет корзины с номером " + index);
        }
        int count = 0;
        for (Listnode node = table[index]; node != null; node = node.next) {
            count++;
        }
        return count;
    }

    private Listnode find(int index, String key) {
        for (Listnode node = table[index]; node != null; node = node.next) {
            if (node.key.equals(key)) {            // строки сравниваем через equals, а не через ==
                return node;
            }
        }
        return null;
    }

    private static void checkKey(String key) {
        if (key == null) {
            throw new IllegalArgumentException("Ключ не может быть null");
        }
    }
}
