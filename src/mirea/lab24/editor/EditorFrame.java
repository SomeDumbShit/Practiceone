package mirea.lab24.editor;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

// каркас редактора: знает только интерфейсы IDocument и ICreateDocument
public class EditorFrame extends JFrame {
    private final ICreateDocument factory;
    private IDocument document;                    // один текущий документ

    public EditorFrame(ICreateDocument factory) {
        this.factory = factory;
        setJMenuBar(createMenuBar());
        setLayout(new BorderLayout());
        showDocument(factory.createNew());

        // крестик окна работает так же, как пункт Exit
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                exit();
            }
        });
        setSize(700, 500);
        setLocationRelativeTo(null);
    }

    private JMenuBar createMenuBar() {
        JMenu fileMenu = new JMenu("File");
        fileMenu.add(createItem("New", event -> newDocument()));
        fileMenu.add(createItem("Open", event -> openDocument()));
        fileMenu.add(createItem("Save", event -> saveDocument()));
        fileMenu.addSeparator();
        fileMenu.add(createItem("Exit", event -> exit()));
        JMenuBar bar = new JMenuBar();
        bar.add(fileMenu);
        return bar;
    }

    private JMenuItem createItem(String title, ActionListener listener) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(listener);
        return item;
    }

    private void showDocument(IDocument newDocument) {
        document = newDocument;
        getContentPane().removeAll();              // убираем компонент прежнего документа
        add(document.getComponent(), BorderLayout.CENTER);
        updateTitle();
        revalidate();                              // пересчитать расположение компонентов
        repaint();
    }

    private void updateTitle() {
        setTitle(document.getTitle() + " - Редактор");
    }

    private void newDocument() {
        if (confirmDiscard()) {
            showDocument(factory.createNew());
        }
    }

    private void openDocument() {
        if (!confirmDiscard()) {
            return;
        }
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;                                // пользователь нажал "Отмена"
        }
        try {
            showDocument(factory.createOpen(chooser.getSelectedFile()));
        } catch (IOException e) {
            showError("Не удалось открыть файл: " + e.getMessage());
        }
    }

    // возвращает true, только если документ действительно сохранен
    private boolean saveDocument() {
        File target = document.getFile();
        if (target == null) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
                return false;
            }
            target = chooser.getSelectedFile();
            if (target.exists() && JOptionPane.showConfirmDialog(this, "Заменить существующий файл?",
                    "Сохранение", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
                return false;
            }
        }
        try {
            document.save(target);
            updateTitle();
            return true;
        } catch (IOException e) {
            showError("Не удалось сохранить файл: " + e.getMessage());
            return false;
        }
    }

    // перед потерей изменений спрашивает пользователя; true - можно продолжать
    private boolean confirmDiscard() {
        if (!document.isModified()) {
            return true;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Сохранить изменения?",
                "Несохраненный документ", JOptionPane.YES_NO_CANCEL_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            return saveDocument();
        }
        return answer == JOptionPane.NO_OPTION;    // Cancel или закрытие диалога - не продолжать
    }

    private void exit() {
        if (confirmDiscard()) {
            dispose();                             // окно закрыто, и программа завершается
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
