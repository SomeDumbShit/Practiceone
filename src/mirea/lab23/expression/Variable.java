package mirea.lab23.expression;

public class Variable implements Expression {
    private final String name;

    public Variable(String name) {
        if (!"x".equals(name) && !"y".equals(name) && !"z".equals(name)) {
            throw new IllegalArgumentException("Переменная должна называться x, y или z");
        }
        this.name = name;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        switch (name) {
            case "x":
                return x;
            case "y":
                return y;
            default:
                return z;
        }
    }
}
