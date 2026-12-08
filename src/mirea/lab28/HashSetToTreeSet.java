package mirea.lab28;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

// задание 1: преобразование HashSet в TreeSet
public class HashSetToTreeSet {

    // Pre: set != null и в нем нет null (TreeSet не умеет сравнивать null со строками)
    // Post: результат содержит те же элементы, отсортированные по возрастанию; исходное множество не изменилось
    public static TreeSet<String> toTreeSet(Set<String> set) {
        Objects.requireNonNull(set, "set == null");
        return new TreeSet<>(set);                 // конструктор копирует элементы и расставляет их в дереве
    }

    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("geeks");
        hashSet.add("practice");
        hashSet.add("contribute");
        hashSet.add("ide");
        hashSet.add("ide");                        // повтор: в множестве он не появится

        System.out.println("HashSet (порядок не гарантируется): " + hashSet);
        TreeSet<String> treeSet = toTreeSet(hashSet);
        System.out.println("TreeSet (по возрастанию): " + treeSet);
        System.out.println("Первый: " + treeSet.first() + ", последний: " + treeSet.last());
        System.out.println("Первый не меньше \"d\": " + treeSet.ceiling("d"));
        System.out.println("Размеры: " + hashSet.size() + " и " + treeSet.size());
    }
}
