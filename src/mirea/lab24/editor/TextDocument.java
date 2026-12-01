package mirea.lab24.editor;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

// конкретный документ: простой текст в кодировке UTF-8
public class TextDocument implements IDocument {
    private final JTextArea area = new JTextArea();
    private final JScrollPane component = new JScrollPane(area);
    private File file;
    private String savedText;                      // текст на момент открытия или сохранения

    public TextDocument() {
        this("", null);
    }

    public TextDocument(String text, File file) {
        area.setText(text);
        area.setCaretPosition(0);                  // курсор в начало
        this.file = file;
        this.savedText = area.getText();
    }

    @Override
    public String getTitle() {
        return file == null ? "Новый документ" : file.getName();
    }

    @Override
    public JComponent getComponent() {
        return component;
    }

    @Override
    public File getFile() {
        return file;
    }

    @Override
    public boolean isModified() {
        return !area.getText().equals(savedText);
    }

    @Override
    public void save(File target) throws IOException {
        String text = area.getText();
        Files.writeString(target.toPath(), text, StandardCharsets.UTF_8);
        file = target;                             // поля меняются только после успешной записи
        savedText = text;
    }
}
