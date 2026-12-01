package mirea.lab23.expression;

public class Const implements Expression {
    private final int value;

    public Const(int value) {
        this.value = value;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return value;                              // константа не зависит от переменных
    }
}
