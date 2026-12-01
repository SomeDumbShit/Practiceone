package mirea.lab23.expression;

// задание 3: общий интерфейс всех частей выражения
public interface Expression extends TripleExpression {

    // одна переменная: значение подставляется вместо любой переменной, имена не учитываются
    default int evaluate(int x) {
        return evaluate(x, x, x);
    }
}
