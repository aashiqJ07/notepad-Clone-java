import javax.swing.*;
import java.awt.*;
import java.io.*;

public class EditorTab extends JPanel {
    JTextArea editor;
    MarkDownPreview preview;
    File file;
    Theme theme;

    public EditorTab(Theme t) {
        theme = t;
        setLayout(new BorderLayout());

        editor = new JTextArea();
        editor.setLineWrap(true);
        editor.setWrapStyleWord(true);
        editor.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        LineNumberView lines = new LineNumberView(editor);
        JScrollPane scroll = new JScrollPane(editor);
        scroll.setRowHeaderView(lines);

        preview = new MarkDownPreview();

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, preview);
        split.setResizeWeight(0.6);

        add(split);

        editor.getDocument().addDocumentListener(preview.listener(editor));
        applyTheme(theme);
    }

    void applyTheme(Theme t) {
        theme = t;
        editor.setBackground(t.bg);
        editor.setForeground(t.fg);
        editor.setCaretColor(t.caret);
        editor.setFont(t.font);
        preview.applyTheme(t);
    }

    void open() {
        JFileChooser c = new JFileChooser();
        if (c.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            file = c.getSelectedFile();
            try {
                editor.setText(new String(java.nio.file.Files.readAllBytes(file.toPath())));
            } catch (Exception e) {}
        }
    }

    void save() {
        if (file == null) {
            saveAs();
            return;
        }
        try (FileWriter w = new FileWriter(file)) {
            w.write(editor.getText());
        } catch (Exception e) {}
    }

    void saveAs() {
        JFileChooser c = new JFileChooser();
        if (c.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            file = c.getSelectedFile();
            save();
        }
    }

    void autosave() {
        if (file != null) save();
    }
}
