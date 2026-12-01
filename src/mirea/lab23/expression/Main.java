package mirea.lab23.expression;

// задание 3: x*x - 2*x + 1 для x из командной строки
public class Main {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Укажите одно целое число x, например: java mirea.lab23.expression.Main 5");
            return;
        }
        Expression expression = new Add(
                new Subtract(
                        new Multiply(new Variable("x"), new Variable("x")),
                        new Multiply(new Const(2), new Variable("x"))),
                new Const(1));
        try {
            int x = Integer.parseInt(args[0].trim());
            System.out.println(expression.evaluate(x));
        } catch (NumberFormatException e) {
            System.out.println("Это не целое 32-битное число: " + args[0]);
        } catch (EvaluationException e) {
            System.out.println(e.getMessage());
        }
    }
}
