package mirea.lab24.editor;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

// фабрика текстовых документов
public class CreateTextDocument implements ICreateDocument {

    @Override
    public IDocument createNew() {
        return new TextDocument();
    }

    @Override
    public IDocument createOpen(File file) throws IOException {
        // если файла нет или это не текст в UTF-8, будет IOException
        String text = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        return new TextDocument(text, file);
    }
}
