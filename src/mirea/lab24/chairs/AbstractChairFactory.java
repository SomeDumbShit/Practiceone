package mirea.lab24.chairs;

// абстрактная фабрика: по методу на каждый вид стула; имена взяты с UML-диаграммы
public interface AbstractChairFactory {

    VictorianChair createVictorianChair();

    MagicChair createMagicanChair();               // "Magican" - написание с диаграммы

    FunctionalChair createFunctionalChair();
}
