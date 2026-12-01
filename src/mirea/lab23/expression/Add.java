package mirea.lab23.expression;

public class Add extends BinaryOperation {

    public Add(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        try {
            return Math.addExact(a, b);          // при выходе за пределы int бросает ArithmeticException
        } catch (ArithmeticException e) {
            throw new EvaluationException("overflow");
        }
    }
}
