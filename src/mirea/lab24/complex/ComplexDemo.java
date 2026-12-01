package mirea.lab24.complex;

import java.util.Scanner;

// задание 1: создание комплексных чисел через фабрику с обработкой исключений
public class ComplexDemo {

    private static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число");
            }
        }
    }

    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();    // дальше работаем с типом интерфейса
        System.out.println("Число по умолчанию: " + factory.createComplex());

        Scanner in = new Scanner(System.in);
        Complex a = factory.createComplex(readInt(in, "a, действительная часть: "),
                readInt(in, "a, мнимая часть: "));
        Complex b = factory.createComplex(readInt(in, "b, действительная часть: "),
                readInt(in, "b, мнимая часть: "));
        try {
            System.out.println("a + b = " + a.add(b));
            System.out.println("a - b = " + a.subtract(b));
            System.out.println("a * b = " + a.multiply(b));
        } catch (ArithmeticException e) {
            System.out.println("Переполнение: результат не помещается в int");
        }
    }
}
