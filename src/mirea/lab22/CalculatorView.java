package mirea.lab22;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

// MVC, представление: только внешний вид, никаких вычислений
public class CalculatorView extends JFrame {
    private static final String[] KEYS = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "0", ".", "Пробел", "+",
        "C", "←", "(-)", "="
    };

    private final JTextField display = new JTextField();
    private final JTextArea history = new JTextArea(10, 18);
    private final JPanel buttons = new JPanel(new GridLayout(5, 4, 4, 4));

    public CalculatorView() {
        super("RPN-калькулятор");
        display.setEditable(false);                // ввод только кнопками
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(display.getFont().deriveFont(22f));
        history.setEditable(false);

        setLayout(new BorderLayout(6, 6));
        add(display, BorderLayout.NORTH);
        add(buttons, BorderLayout.CENTER);
        add(new JScrollPane(history), BorderLayout.EAST);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 380);
        setLocationRelativeTo(null);               // окно по центру экрана
    }

    // создает кнопки и назначает им общий обработчик, который передал контроллер
    public void addKeys(ActionListener listener) {
        for (String key : KEYS) {
            JButton button = new JButton(key);
            button.addActionListener(listener);
            buttons.add(button);
        }
    }

    public void showExpression(String text) {
        display.setText(text);
    }

    public void addHistory(String line) {
        history.append(line + "\n");
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
