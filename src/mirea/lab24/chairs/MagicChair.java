package mirea.lab24.chairs;

public class MagicChair implements Chair {

    public void doMagic() {
        System.out.println("Магический стул творит волшебство!");
    }

    @Override
    public String toString() {
        return "магический стул";
    }
}
