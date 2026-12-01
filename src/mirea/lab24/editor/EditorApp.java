package mirea.lab24.editor;

import javax.swing.SwingUtilities;

// запуск: только здесь выбирается конкретная фабрика документов
public class EditorApp {

    public static void main(String[] args) {
        ICreateDocument factory = new CreateTextDocument();
        SwingUtilities.invokeLater(() -> new EditorFrame(factory).setVisible(true));
    }
}
