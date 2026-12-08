package mirea.lab28;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

// задание 2: словарь "фамилия - имя" и подсчет одинаковых имен и фамилий
// по требованиям класс ничего не печатает и не читает с клавиатуры, результаты проверяет NameMapTest
public class NameMap {

    // Post: результат содержит ровно 10 записей (фамилия, имя)
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Иван");
        map.put("Сидоров", "Пётр");
        map.put("Смирнов", "Мария");
        map.put("Кузнецова", "Мария");
        map.put("Попов", "Алексей");
        map.put("Соколова", "Анна");
        map.put("Лебедев", "Иван");
        map.put("Морозова", "Анна");
        map.put("Волков", "Дмитрий");
        return map;
    }

    // Pre: map != null
    // Post: результат - число людей, имя которых равно firstName
    public static int getSameFirstNameCount(Map<String, String> map, String firstName) {
        return countEqual(map.values(), firstName);
    }

    // Pre: map != null
    // Post: результат - число людей с такой фамилией; в Map ключи уникальны, поэтому результат 0 или 1
    public static int getSameLastNameCount(Map<String, String> map, String lastName) {
        return countEqual(map.keySet(), lastName);
    }

    // Pre: map != null
    // Post: результат - число людей, чье имя встречается в словаре хотя бы дважды
    public static int getSameFirstNameCount(Map<String, String> map) {
        return countShared(map.values());
    }

    // Pre: map != null
    // Post: результат - число людей, чья фамилия встречается в словаре хотя бы дважды; для Map всегда 0
    public static int getSameLastNameCount(Map<String, String> map) {
        return countShared(map.keySet());
    }

    private static int countEqual(Collection<String> items, String wanted) {
        Objects.requireNonNull(items, "map == null");
        int count = 0;
        for (String item : items) {
            if (Objects.equals(item, wanted)) {
                count++;
            }
        }
        return count;
    }

    // сколько элементов имеют хотя бы одного "двойника" в коллекции
    private static int countShared(Collection<String> items) {
        Objects.requireNonNull(items, "map == null");
        Map<String, Integer> frequency = new HashMap<>();
        for (String item : items) {
            frequency.merge(item, 1, Integer::sum);    // увеличиваем счетчик этого значения на 1
        }
        int shared = 0;
        for (int times : frequency.values()) {
            if (times > 1) {
                shared += times;
            }
        }
        return shared;
    }
}
