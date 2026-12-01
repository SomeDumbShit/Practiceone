package mirea.lab24.complex;

// комплексное число real + image*i с целыми частями
public class Complex {
    private final int real;
    private final int image;

    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public int getReal() {
        return real;
    }

    public int getImage() {
        return image;
    }

    // при переполнении int методы addExact, subtractExact, multiplyExact бросают ArithmeticException
    public Complex add(Complex other) {
        return new Complex(Math.addExact(real, other.real), Math.addExact(image, other.image));
    }

    public Complex subtract(Complex other) {
        return new Complex(Math.subtractExact(real, other.real), Math.subtractExact(image, other.image));
    }

    // (a + bi)(c + di) = (ac - bd) + (ad + bc)i
    public Complex multiply(Complex other) {
        int newReal = Math.subtractExact(Math.multiplyExact(real, other.real),
                Math.multiplyExact(image, other.image));
        int newImage = Math.addExact(Math.multiplyExact(real, other.image),
                Math.multiplyExact(image, other.real));
        return new Complex(newReal, newImage);
    }

    @Override
    public String toString() {
        // long нужен, чтобы взять модуль даже от -2147483648
        String sign = image < 0 ? " - " : " + ";
        return real + sign + Math.abs((long) image) + "i";
    }
}
