package mirea.lab28;

import java.util.Objects;

// класс из примера методички: equals и hashCode нужны, чтобы Student можно было использовать как ключ
public class Student {
    private int number;                            // номер студенческого билета
    private String name;
    private int age;

    public Student(int number, String name, int age) {
        this.number = number;
        this.name = name;
        this.age = age;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // два студента равны, если равны все три поля
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Student student = (Student) o;
        return number == student.number && age == student.age && Objects.equals(name, student.name);
    }

    // равные студенты обязаны иметь равный хеш-код, поэтому берутся те же три поля
    @Override
    public int hashCode() {
        return Objects.hash(number, name, age);
    }

    @Override
    public String toString() {
        return "Student{number=" + number + ", name='" + name + "', age=" + age + '}';
    }
}
