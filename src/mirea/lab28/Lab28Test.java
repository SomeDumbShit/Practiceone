package mirea.lab28;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

// тесты всех заданий ПР28
public class Lab28Test {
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

    private static void expectThrows(String name, Class<? extends Exception> type, Runnable action) {
        try {
            action.run();
            check(name, false);
        } catch (RuntimeException e) {
            check(name, type.isInstance(e));
        }
    }

    private static void testTreeSet() {
        Set<String> source = new HashSet<>(java.util.List.of("geeks", "practice", "contribute", "ide"));
        TreeSet<String> tree = HashSetToTreeSet.toTreeSet(source);
        check("treeset: порядок", tree.toString().equals("[contribute, geeks, ide, practice]"));
        check("treeset: исходное не изменилось", source.size() == 4);
        check("treeset: first и last", tree.first().equals("contribute") && tree.last().equals("practice"));
        check("treeset: пустое", HashSetToTreeSet.toTreeSet(new HashSet<>()).isEmpty());
        Set<String> withNull = new HashSet<>();
        withNull.add(null);
        expectThrows("treeset: null внутри", NullPointerException.class, () -> HashSetToTreeSet.toTreeSet(withNull));
        expectThrows("treeset: null вместо множества", NullPointerException.class, () -> HashSetToTreeSet.toTreeSet(null));
    }

    private static void testNameMap() {
        HashMap<String, String> map = NameMap.createMap();
        check("map: 10 записей", map.size() == 10);
        check("map: имя Иван", NameMap.getSameFirstNameCount(map, "Иван") == 3);
        check("map: имя Мария", NameMap.getSameFirstNameCount(map, "Мария") == 2);
        check("map: имя Дмитрий", NameMap.getSameFirstNameCount(map, "Дмитрий") == 1);
        check("map: нет имени", NameMap.getSameFirstNameCount(map, "Борис") == 0);
        check("map: фамилия есть", NameMap.getSameLastNameCount(map, "Иванов") == 1);
        check("map: фамилии нет", NameMap.getSameLastNameCount(map, "Сидорова") == 0);
        check("map: люди с общим именем", NameMap.getSameFirstNameCount(map) == 7);
        check("map: люди с общей фамилией", NameMap.getSameLastNameCount(map) == 0);
        check("map: пустой словарь", NameMap.getSameFirstNameCount(new HashMap<>()) == 0);
        Map<String, String> withNull = new HashMap<>();
        withNull.put("А", null);
        withNull.put("Б", null);
        check("map: null в значениях", NameMap.getSameFirstNameCount(withNull, null) == 2);
        expectThrows("map: null вместо словаря", NullPointerException.class, () -> NameMap.getSameFirstNameCount(null, "x"));
        expectThrows("map: null вместо словаря 2", NullPointerException.class, () -> NameMap.getSameLastNameCount(null));
    }

    private static void testStudent() {
        Student a = new Student(1, "Anna", 19);
        Student b = new Student(1, "Anna", 19);
        check("student: equals", a.equals(b) && b.equals(a) && a.equals(a));
        check("student: hashCode", a.hashCode() == b.hashCode());
        check("student: различие по возрасту", !a.equals(new Student(1, "Anna", 20)));
        check("student: null и чужой класс", !a.equals(null) && !a.equals("Anna"));
        check("student: name == null", new Student(1, null, 1).equals(new Student(1, null, 1)));
        Map<Student, String> rooms = new HashMap<>();
        rooms.put(a, "101");
        check("student: ключ в HashMap", "101".equals(rooms.get(b)) && rooms.get(new Student(2, "Anna", 19)) == null);
        a.setAge(25);
        check("student: сеттеры", a.getAge() == 25 && a.getNumber() == 1 && a.getName().equals("Anna"));
    }

    private static void testRealHashtab() {
        RealHashtab<String> table = new RealHashtab<>(10);
        check("real: hash(0)", table.hash(0.0) == 0 && table.hash(-0.0) == 0);
        check("real: hash(0.55)", table.hash(0.55) == 5);
        check("real: hash почти 1", table.hash(Math.nextDown(1.0)) == 9);
        check("real: put новый", table.put(0.25, "a") == null && table.size() == 1);
        check("real: put замена", "a".equals(table.put(0.25, "b")) && table.size() == 1);
        check("real: get", "b".equals(table.get(0.25)) && table.get(0.26) == null);
        check("real: containsKey", table.containsKey(0.25) && !table.containsKey(0.75));
        check("real: -0.0 равен 0.0", table.put(0.0, "ноль") == null && "ноль".equals(table.get(-0.0)));
        check("real: remove", "b".equals(table.remove(0.25)) && table.get(0.25) == null && table.size() == 1);
        check("real: remove нет", table.remove(0.25) == null);
        check("real: точное сравнение", table.put(0.1 + 0.2, "x") == null && table.get(0.3) == null);

        // все ключи в одной корзине - цепочка и удаление из ее середины
        RealHashtab<Integer> chain = new RealHashtab<>(1);
        for (int i = 0; i < 5; i++) {
            chain.put(i / 10.0, i);
        }
        check("real: цепочка", chain.bucketSizes()[0] == 5 && chain.size() == 5);
        check("real: удаление из середины", chain.remove(0.2) == 2 && chain.get(0.3) == 3 && chain.get(0.1) == 1);

        // другой промежуток
        RealHashtab<String> temperatures = new RealHashtab<>(4, -50.0, 50.0);
        check("real: промежуток", temperatures.hash(-50.0) == 0 && temperatures.hash(0.0) == 2 && temperatures.hash(49.99) == 3);

        // случайные операции против HashMap
        RealHashtab<Integer> mine = new RealHashtab<>(13, -5.0, 5.0);
        Map<Double, Integer> sample = new HashMap<>();
        Random random = new Random(1);
        boolean same = true;
        for (int step = 0; step < 20000; step++) {
            double key = (random.nextInt(60) - 30) / 6.0;           // 60 разных ключей из [-5, 5)
            int action = random.nextInt(3);
            if (action == 0) {
                same &= java.util.Objects.equals(mine.put(key, step), sample.put(key, step));
            } else if (action == 1) {
                same &= java.util.Objects.equals(mine.remove(key), sample.remove(key));
            } else {
                same &= java.util.Objects.equals(mine.get(key), sample.get(key));
            }
            same &= mine.size() == sample.size();
        }
        check("real: случайные операции", same);

        // защита от неверных действий
        expectThrows("real: ключ NaN", IllegalArgumentException.class, () -> table.put(Double.NaN, "x"));
        expectThrows("real: ключ 1.0", IllegalArgumentException.class, () -> table.put(1.0, "x"));
        expectThrows("real: отрицательный ключ", IllegalArgumentException.class, () -> table.get(-0.1));
        expectThrows("real: бесконечность", IllegalArgumentException.class, () -> table.remove(Double.POSITIVE_INFINITY));
        expectThrows("real: размер 0", IllegalArgumentException.class, () -> new RealHashtab<String>(0));
        expectThrows("real: min >= max", IllegalArgumentException.class, () -> new RealHashtab<String>(3, 1.0, 1.0));
        expectThrows("real: бесконечная граница", IllegalArgumentException.class,
                () -> new RealHashtab<String>(3, 0.0, Double.POSITIVE_INFINITY));
        expectThrows("real: слишком широкий промежуток", IllegalArgumentException.class,
                () -> new RealHashtab<String>(3, -Double.MAX_VALUE, Double.MAX_VALUE));
    }

    public static void main(String[] args) {
        testTreeSet();
        testNameMap();
        testStudent();
        testRealHashtab();
        System.out.println("Тесты ПР28: пройдено " + passed + ", провалено " + failed);
    }
}
