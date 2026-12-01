package mirea.lab24.chairs;

// клиент знает только интерфейс Chair, а не конкретные классы стульев
public class Client {
    public Chair chair;                            // поле открытое, потому что так на диаграмме (+ chair)

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    // метод с диаграммы: клиент садится на ранее выбранный стул
    public void sit() {
        if (chair == null) {
            System.out.println("Клиенту не на что сесть: стул не выбран");
            return;
        }
        System.out.println("Клиент сел. Это " + chair);
    }

    // метод из текста задания: Sit(Chair chair)
    public void sit(Chair chair) {
        setChair(chair);
        sit();
    }
}
