import java.awt.Color;
import java.awt.Font;

public class Theme {
    public Color bg;
    public Color fg;
    public Color menuBg;
    public Color menuFg;
    public Color caret;
    public Color lineBg;
    public Color lineFg;
    public Font font;

    public static Theme light() {
        Theme t = new Theme();
        t.bg = new Color(250,250,250);
        t.fg = new Color(30,30,30);
        t.menuBg = new Color(245,245,245);
        t.menuFg = new Color(20,20,20);
        t.caret = Color.BLACK;
        t.lineBg = new Color(240,240,240);
        t.lineFg = new Color(120,120,120);
        t.font = new Font("Segoe UI", Font.PLAIN, 16);
        return t;
    }

    public static Theme dark() {
        Theme t = new Theme();
        t.bg = new Color(30,30,30);
        t.fg = new Color(220,220,220);
        t.menuBg = new Color(40,40,40);
        t.menuFg = new Color(230,230,230);
        t.caret = Color.WHITE;
        t.lineBg = new Color(45,45,45);
        t.lineFg = new Color(140,140,140);
        t.font = new Font("Segoe UI", Font.PLAIN, 16);
        return t;
    }
}
