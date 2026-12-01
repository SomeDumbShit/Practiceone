package mirea.lab24.editor;

import java.io.File;
import java.io.IOException;
import javax.swing.JComponent;

// задание 3: общие свойства и операции любого документа
public interface IDocument {

    // название документа для заголовка окна
    String getTitle();

    // компонент, который каркас показывает в окне и в котором редактируется документ
    JComponent getComponent();

    // файл документа; null - документ еще ни разу не сохраняли
    File getFile();

    // true - есть несохраненные изменения
    boolean isModified();

    void save(File file) throws IOException;
}
