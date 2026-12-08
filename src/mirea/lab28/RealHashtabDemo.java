package mirea.lab28;

// задание 3: демонстрация хеш-таблицы с вещественными ключами
public class RealHashtabDemo {

    public static void main(String[] args) {
        RealHashtab<String> table = new RealHashtab<>(5);
        double[] keys = {0.05, 0.12, 0.33, 0.37, 0.5, 0.51, 0.74, 0.9, 0.95, 0.999};
        for (double key : keys) {
            table.put(key, "значение " + key);
            System.out.println("Ключ " + key + " -> корзина " + table.hash(key));
        }
        System.out.println(table);
        System.out.println("get(0.37) = " + table.get(0.37));
        System.out.println("get(0.4) = " + table.get(0.4));
        System.out.println("remove(0.37) = " + table.remove(0.37));
        System.out.println("get(0.37) = " + table.get(0.37));
        System.out.println(table);

        // тот же класс для температур от -50 до 50 градусов
        RealHashtab<String> temperatures = new RealHashtab<>(4, -50.0, 50.0);
        temperatures.put(-36.6, "очень холодно");
        temperatures.put(0.0, "лед тает");
        temperatures.put(36.6, "жарко");
        System.out.println("Температуры: " + temperatures + ", get(36.6) = " + temperatures.get(36.6));
        try {
            temperatures.put(50.0, "слишком жарко");           // верхняя граница в промежуток не входит
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
