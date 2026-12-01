package mirea.lab23.expression;

public class Divide extends BinaryOperation {

    public Divide(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        if (b == 0) {
            throw new EvaluationException("division by zero");
        }
        // единственное переполнение при делении: -2147483648 / -1
        if (a == Integer.MIN_VALUE && b == -1) {
            throw new EvaluationException("overflow");
        }
        return a / b;                              // деление целых: дробная часть отбрасывается
    }
}
