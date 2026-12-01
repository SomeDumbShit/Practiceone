package mirea.lab23.expression;

import java.util.Objects;

// общий базовый класс бинарных операций: вычисляет обе части и применяет операцию наследника
public abstract class BinaryOperation implements Expression {
    private final Expression left;
    private final Expression right;

    protected BinaryOperation(Expression left, Expression right) {
        this.left = Objects.requireNonNull(left);
        this.right = Objects.requireNonNull(right);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return apply(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }

    protected abstract int apply(int a, int b);
}
