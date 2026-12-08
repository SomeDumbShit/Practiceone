package mirea.lab28;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.TreeMap;

// пример из методички: поиск студента в ассоциативном массиве по ключу
public class StudentMapDemo {

    public static void main(String[] args) {
        Map<String, Student> map = new Hashtable<>();
        Student st = new Student(0, "Alex", 18);
        map.put("Alex", st);
        System.out.println(map.get("Alex"));
        System.out.println(map.get("Al" + "ex"));          // другой объект String, но равная строка
        System.out.println(map.get(st.getName()));
        String s = "a";
        s = s.toUpperCase() + "lex";                       // строка собрана во время работы программы
        System.out.println(map.get(s));                    // ключ все равно найден: сравнение идет через equals

        // Student в роли ключа: поиск работает благодаря equals и hashCode
        Map<Student, String> rooms = new HashMap<>();
        rooms.put(new Student(1, "Anna", 19), "комната 101");
        System.out.println(rooms.get(new Student(1, "Anna", 19)));
        System.out.println(rooms.get(new Student(1, "Anna", 20)));

        // TreeMap хранит ключи по возрастанию
        Map<String, Student> sorted = new TreeMap<>(map);
        sorted.put("Boris", new Student(2, "Boris", 20));
        System.out.println(sorted.keySet());
    }
}
