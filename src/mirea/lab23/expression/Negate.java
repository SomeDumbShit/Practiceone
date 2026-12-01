package mirea.lab23.expression;

import java.util.Objects;

// задание 4: унарный минус
public class Negate implements Expression {
    private final Expression operand;

    public Negate(Expression operand) {
        this.operand = Objects.requireNonNull(operand);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        int value = operand.evaluate(x, y, z);
        if (value == Integer.MIN_VALUE) {          // числа 2147483648 в int нет
            throw new EvaluationException("overflow");
        }
        return -value;
    }
}
