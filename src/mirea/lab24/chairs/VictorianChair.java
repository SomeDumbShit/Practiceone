package mirea.lab24.chairs;

public class VictorianChair implements Chair {
    private final int age;

    public VictorianChair(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "викторианский стул, возраст (лет): " + age;
    }
}
