package mirea.lab23.expression;

// задание 4: таблица значений разобранного выражения для x от 0 до 10
public class TableMain {

    public static void main(String[] args) {
        // без аргумента берется пример из задания; выражение с пробелами передается в кавычках
        String source = args.length > 0 ? args[0] : "1000000*x*x*x*x*x/(x-1)";
        TripleExpression expression;
        try {
            expression = new ExpressionParser().parse(source);
        } catch (ParseException e) {
            System.out.println(e.getMessage());
            return;
        }
        System.out.println("x\tf");
        for (int x = 0; x <= 10; x++) {
            try {
                System.out.println(x + "\t" + expression.evaluate(x, 0, 0));
            } catch (EvaluationException e) {
                System.out.println(x + "\t" + e.getMessage());
            }
        }
    }
}
