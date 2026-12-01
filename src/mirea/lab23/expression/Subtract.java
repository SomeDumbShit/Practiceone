package mirea.lab23.expression;

public class Subtract extends BinaryOperation {

    public Subtract(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        try {
            return Math.subtractExact(a, b);          // при выходе за пределы int бросает ArithmeticException
        } catch (ArithmeticException e) {
            throw new EvaluationException("overflow");
        }
    }
}
