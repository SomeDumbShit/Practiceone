package mirea.lab22;

import java.util.Scanner;

// задание 1: консольный RPN-калькулятор
public class ConsoleCalculator {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        RpnCalculator calculator = new RpnCalculator();
        System.out.println("Введите выражение в ОПЗ через пробел, например: 2 3 * 4 5 * +");
        System.out.println("Пустая строка - выход");
        while (true) {
            System.out.print("> ");
            if (!in.hasNextLine()) {
                break;
            }
            String line = in.nextLine();
            if (line.isBlank()) {
                break;
            }
            try {
                System.out.println("= " + RpnCalculator.format(calculator.evaluate(line)));
            } catch (RpnException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
