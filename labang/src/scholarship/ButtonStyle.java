package scholarship;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.AbstractButton;
import javax.swing.border.LineBorder;

/**
 * Applies consistent button styling with hover and click "light" effects.
 */
public class ButtonStyle {

    // Default colors
    private static final Color BG_DEFAULT = new Color(153, 204, 255);
    private static final Color BG_HOVER = new Color(179, 217, 255);
    private static final Color BG_PRESSED = new Color(200, 230, 255);
    private static final Color BORDER_COLOR = new Color(102, 153, 204);

    /**
     * Style a button with design and click-to-light effect.
     */
    public static void apply(AbstractButton btn) {
        apply(btn, BG_DEFAULT, BG_HOVER, BG_PRESSED);
    }

    /**
     * Style with custom base color.
     */
    public static void apply(AbstractButton btn, Color baseColor) {
        Color hover = brighten(baseColor, 1.15f);
        Color pressed = brighten(baseColor, 1.35f);
        apply(btn, baseColor, hover, pressed);
    }

    public static void apply(AbstractButton btn, Color base, Color hover, Color pressed) {
        btn.setOpaque(true);
        btn.setFocusPainted(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(true);
        btn.setBorder(new LineBorder(BORDER_COLOR, 1));
        btn.setBackground(base);
        btn.setForeground(Color.BLACK);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (btn.getFont() != null && btn.getFont().getSize() < 14) {
            btn.setFont(btn.getFont().deriveFont(Font.PLAIN, 14));
        }

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (btn.getModel().isPressed()) return;
                btn.setBackground(hover);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(base);
            }
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                btn.setBackground(pressed);
            }
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                btn.setBackground(btn.getModel().isRollover() ? hover : base);
            }
        });
    }

    private static Color brighten(Color c, float factor) {
        int r = Math.min(255, (int)(c.getRed() * factor));
        int g = Math.min(255, (int)(c.getGreen() * factor));
        int b = Math.min(255, (int)(c.getBlue() * factor));
        return new Color(r, g, b);
    }
}
