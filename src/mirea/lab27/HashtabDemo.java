package mirea.lab27;

// задания 2-3: словарь из 10 элементов, поиск по ключу и удаление
public class HashtabDemo {

    private static void printLookup(Hashtab dictionary, String key) {
        Hashtab.Listnode node = dictionary.hashtabLookup(key);
        if (node == null) {
            System.out.println("Ключ \"" + key + "\" не найден");
        } else {
            System.out.println("Найдено: " + node.getKey() + " -> " + node.getValue());
        }
    }

    public static void main(String[] args) {
        Hashtab dictionary = new Hashtab(8);       // 10 ключей на 8 корзин: коллизии неизбежны
        String[] keys = {"John Smith", "Lisa Smith", "Sam Doe", "Sandra Dee", "Ted Baker",
            "Ivan Petrov", "Anna Sidorova", "Oleg Kuznetsov", "Maria Popova", "Dmitry Volkov"};

        System.out.println("Задание 2. Добавляем 10 элементов");
        for (int i = 0; i < keys.length; i++) {
            dictionary.hashtabAdd(keys[i], 1000 + i * 111);   // значение выбрано произвольно
            System.out.println(keys[i] + " -> корзина " + dictionary.hashtabHash(keys[i]));
        }
        System.out.println("Элементов в словаре: " + dictionary.size());
        for (int i = 0; i < dictionary.capacity(); i++) {
            System.out.println("Корзина " + i + ": узлов " + dictionary.chainLength(i));
        }

        System.out.println("Задание 3. Поиск и удаление");
        printLookup(dictionary, "Sam Doe");
        printLookup(dictionary, "Nobody");
        System.out.println("Удаляем Sam Doe: " + dictionary.hashtabDelete("Sam Doe"));
        printLookup(dictionary, "Sam Doe");
        System.out.println("Удаляем Sam Doe еще раз: " + dictionary.hashtabDelete("Sam Doe"));
        System.out.println("Элементов в словаре: " + dictionary.size());
    }
}
