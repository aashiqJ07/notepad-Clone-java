import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;

public class MarkDownPreview extends JScrollPane {
    JEditorPane pane;

    public MarkDownPreview() {
        pane = new JEditorPane("text/html", "");
        pane.setEditable(false);
        setViewportView(pane);
    }

    DocumentListener listener(JTextArea src) {
        return new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { render(src); }
            public void removeUpdate(DocumentEvent e) { render(src); }
            public void changedUpdate(DocumentEvent e) {}
        };
    }

    void render(JTextArea src) {
        String html = src.getText()
                .replaceAll("(?m)^# (.*)", "<h1>$1</h1>")
                .replaceAll("(?m)^## (.*)", "<h2>$1</h2>")
                .replaceAll("\\*\\*(.*?)\\*\\*", "<b>$1</b>")
                .replaceAll("\\*(.*?)\\*", "<i>$1</i>")
                .replaceAll("\n", "<br>");
        pane.setText("<html><body>" + html + "</body></html>");
    }

    void applyTheme(Theme t) {
        pane.setBackground(t.bg);
        pane.setForeground(t.fg);
        pane.setFont(t.font);
    }
}
