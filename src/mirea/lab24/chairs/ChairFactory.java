package mirea.lab24.chairs;

public class ChairFactory implements AbstractChairFactory {
    private static final int DEFAULT_AGE = 150;    // у метода фабрики на диаграмме нет параметров

    @Override
    public VictorianChair createVictorianChair() {
        return new VictorianChair(DEFAULT_AGE);
    }

    @Override
    public MagicChair createMagicanChair() {
        return new MagicChair();
    }

    @Override
    public FunctionalChair createFunctionalChair() {
        return new FunctionalChair();
    }
}
