package mirea.lab24.editor;

import java.io.File;
import java.io.IOException;

// фабричный интерфейс: в задании методы названы CreateNew и CreateOpen
public interface ICreateDocument {

    IDocument createNew();

    IDocument createOpen(File file) throws IOException;
}
