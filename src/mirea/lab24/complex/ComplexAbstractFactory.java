package mirea.lab24.complex;

// интерфейс фабрики по UML-диаграмме (на ней в названии опечатка: CompexAbstractFactory)
public interface ComplexAbstractFactory {

    Complex createComplex();

    // на диаграмме метод написан с большой буквы; по правилам Java имя метода начинается с маленькой
    Complex createComplex(int real, int image);
}
