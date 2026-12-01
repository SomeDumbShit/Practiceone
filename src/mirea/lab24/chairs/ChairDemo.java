package mirea.lab24.chairs;

// задание 2: абстрактная фабрика стульев
public class ChairDemo {

    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();
        client.sit();                              // стула еще нет

        VictorianChair victorian = factory.createVictorianChair();
        MagicChair magic = factory.createMagicanChair();
        FunctionalChair functional = factory.createFunctionalChair();

        Chair[] chairs = {victorian, magic, functional};
        for (Chair chair : chairs) {
            client.sit(chair);
        }

        System.out.println("getAge() = " + victorian.getAge());
        magic.doMagic();
        System.out.println("sum(2, 3) = " + functional.sum(2, 3));
    }
}
