package mirea.lab24.complex;

public class ConcreteFactory implements ComplexAbstractFactory {

    @Override
    public Complex createComplex() {
        return new Complex(0, 0);                  // число по умолчанию
    }

    @Override
    public Complex createComplex(int real, int image) {
        return new Complex(real, image);
    }
}
