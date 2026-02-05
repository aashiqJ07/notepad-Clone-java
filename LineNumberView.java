import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;

public class LineNumberView extends JPanel {
    JTextArea text;

    public LineNumberView(JTextArea t) {
        text = t;
        text.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { repaint(); }
            public void removeUpdate(DocumentEvent e) { repaint(); }
            public void changedUpdate(DocumentEvent e) {}
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int h = text.getFontMetrics(text.getFont()).getHeight();
        int lines = text.getLineCount();
        for (int i = 0; i < lines; i++)
            g.drawString(String.valueOf(i + 1), 5, (i + 1) * h);
    }

    public Dimension getPreferredSize() {
        return new Dimension(40, text.getHeight());
    }
}
