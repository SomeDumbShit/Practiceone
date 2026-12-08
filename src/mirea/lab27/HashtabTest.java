package mirea.lab27;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

// тесты хеш-таблицы
public class HashtabTest {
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

    // проверяет, что действие бросает исключение нужного типа
    private static void expectThrows(String name, Class<? extends Exception> type, Runnable action) {
        try {
            action.run();
            check(name, false);
        } catch (RuntimeException e) {
            check(name, type.isInstance(e));
        }
    }

    public static void main(String[] args) {
        Hashtab table = new Hashtab(5);
        check("пустая таблица", table.size() == 0 && table.hashtabLookup("a") == null);

        // хеш-функция
        check("хеш равных ключей", table.hashtabHash("Lisa") == table.hashtabHash(new String("Lisa")));
        check("хеш пустой строки", table.hashtabHash("") == 0);
        boolean inRange = true;
        for (String key : new String[]{"a", "Sam Doe", "я", "очень длинный ключ ".repeat(100)}) {
            int hash = table.hashtabHash(key);
            inRange &= hash >= 0 && hash < table.capacity();
        }
        check("хеш в пределах таблицы", inRange);
        check("хеш по формуле", table.hashtabHash("ab") == (97 * 31 + 98) % 5);

        // добавление и замена
        check("add новый", table.hashtabAdd("one", 1));
        check("add замена", !table.hashtabAdd("one", 11) && table.size() == 1);
        check("lookup значение", table.hashtabLookup("one").getValue() == 11);
        check("lookup ключ", table.hashtabLookup("one").getKey().equals("one"));
        check("lookup нет", table.hashtabLookup("two") == null);

        // коллизии: в таблице из одной корзины все ключи лежат в одной цепочке
        Hashtab single = new Hashtab(1);
        for (int i = 0; i < 6; i++) {
            single.hashtabAdd("k" + i, i);
        }
        check("цепочка", single.chainLength(0) == 6 && single.size() == 6);
        check("удаление из середины", single.hashtabDelete("k3") && single.hashtabLookup("k3") == null);
        check("удаление первого", single.hashtabDelete("k5") && single.chainLength(0) == 4);
        check("удаление последнего", single.hashtabDelete("k0") && single.hashtabLookup("k4") != null);
        check("остальные на месте", single.hashtabLookup("k1").getValue() == 1 && single.hashtabLookup("k2").getValue() == 2);
        check("удаление несуществующего", !single.hashtabDelete("k3") && single.size() == 3);

        // hashtabInit
        single.hashtabInit();
        check("init очищает", single.size() == 0 && single.chainLength(0) == 0 && single.hashtabLookup("k1") == null);

        // случайные операции, сравниваем с HashMap из стандартной библиотеки
        Hashtab mine = new Hashtab(7);
        Map<String, Integer> sample = new HashMap<>();
        Random random = new Random(1);
        boolean same = true;
        for (int step = 0; step < 20000; step++) {
            String key = "key" + random.nextInt(50);
            int action = random.nextInt(3);
            if (action == 0) {
                mine.hashtabAdd(key, step);
                sample.put(key, step);
            } else if (action == 1) {
                same &= mine.hashtabDelete(key) == (sample.remove(key) != null);
            } else {
                Hashtab.Listnode node = mine.hashtabLookup(key);
                same &= (node == null) == !sample.containsKey(key);
                same &= node == null || node.getValue() == sample.get(key);
            }
            same &= mine.size() == sample.size();
        }
        check("случайные операции", same);

        // защита от неверных действий
        expectThrows("размер 0", IllegalArgumentException.class, () -> new Hashtab(0));
        expectThrows("add null", IllegalArgumentException.class, () -> table.hashtabAdd(null, 1));
        expectThrows("lookup null", IllegalArgumentException.class, () -> table.hashtabLookup(null));
        expectThrows("delete null", IllegalArgumentException.class, () -> table.hashtabDelete(null));
        expectThrows("hash null", IllegalArgumentException.class, () -> table.hashtabHash(null));
        expectThrows("chainLength(-1)", IndexOutOfBoundsException.class, () -> table.chainLength(-1));
        expectThrows("chainLength(5)", IndexOutOfBoundsException.class, () -> table.chainLength(5));

        System.out.println("Тесты хеш-таблицы: пройдено " + passed + ", провалено " + failed);
    }
}
