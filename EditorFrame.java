import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class EditorFrame extends JFrame {
    private JTabbedPane tabs;
    private Theme theme;
    private boolean dark;

    public EditorFrame() {
        setTitle("Aesthetic Notepad");
        setSize(1100,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        tabs = new JTabbedPane();
        add(tabs);

        setJMenuBar(menu());
        theme = Theme.light();
        addTab();

        autosave();

        setVisible(true);
    }

    private JMenuBar menu() {
        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenu view = new JMenu("View");

        JMenuItem newTab = new JMenuItem("New Tab");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem saveAs = new JMenuItem("Save As");
        JMenuItem close = new JMenuItem("Close Tab");
        JMenuItem themeToggle = new JMenuItem("Toggle Dark Mode");

        newTab.addActionListener(e -> addTab());
        open.addActionListener(e -> current().open());
        save.addActionListener(e -> current().save());
        saveAs.addActionListener(e -> current().saveAs());
        close.addActionListener(e -> tabs.remove(tabs.getSelectedIndex()));
        themeToggle.addActionListener(e -> toggleTheme());

        file.add(newTab);
        file.add(open);
        file.add(save);
        file.add(saveAs);
        file.add(close);

        view.add(themeToggle);

        bar.add(file);
        bar.add(view);

        return bar;
    }

    private void addTab() {
        EditorTab tab = new EditorTab(theme);
        tabs.add("Untitled", tab);
        tabs.setSelectedComponent(tab);
    }

    private EditorTab current() {
        return (EditorTab) tabs.getSelectedComponent();
    }

    private void toggleTheme() {
        dark = !dark;
        theme = dark ? Theme.dark() : Theme.light();
        for (int i = 0; i < tabs.getTabCount(); i++)
            ((EditorTab)tabs.getComponentAt(i)).applyTheme(theme);
        repaint();
    }

    private void autosave() {
        Timer t = new Timer(true);
        t.schedule(new TimerTask() {
            public void run() {
                for (int i = 0; i < tabs.getTabCount(); i++)
                    ((EditorTab)tabs.getComponentAt(i)).autosave();
            }
        }, 10000, 10000);
    }
}
