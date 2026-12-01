package mirea.lab24.chairs;

public class FunctionalChair implements Chair {

    public int sum(int a, int b) {
        return a + b;
    }

    @Override
    public String toString() {
        return "многофункциональный стул";
    }
}
