package mirea.lab22;

import javax.swing.SwingUtilities;

// задание 2: запуск графического калькулятора
public class CalculatorApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {         // окно создается в потоке обработки событий Swing
            CalculatorView view = new CalculatorView();
            new CalculatorController(new CalculatorModel(), view);
            view.setVisible(true);
        });
    }
}
