import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.border.BevelBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeListener;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicTextAreaUI;
import javax.swing.plaf.basic.BasicTextFieldUI;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public final class UiUtil {
    // Classic Windows 98/2000 "3D face" gray with a lively blue accent
    public static final Color BG = new Color(212, 208, 200);
    public static final Color PANEL_BG = BG;
    public static final Color TEXT_BG = Color.WHITE;
    public static final Color BUTTON_BG = new Color(232, 229, 222);
    public static final Color BUTTON_HOVER = new Color(214, 228, 250);
    public static final Color BUTTON_PRESSED = new Color(180, 202, 238);
    public static final Color TITLE_START = new Color(10, 36, 106);
    public static final Color TITLE_END = new Color(58, 110, 165);
    public static final Color ACCENT = new Color(0, 84, 227);
    public static final Color LABEL_TEXT = new Color(32, 32, 32);
    public static final Color SELECTION_BG = new Color(180, 210, 255);

    private static final Color HIGHLIGHT = Color.WHITE;
    private static final Color LIGHT_SHADOW = new Color(223, 223, 223);
    private static final Color SHADOW = new Color(128, 128, 128);
    private static final Color DARK_SHADOW = new Color(64, 64, 64);
    private static final Font UI_FONT = new Font("Tahoma", Font.PLAIN, 12);
    private static final Font BOLD_FONT = new Font("Tahoma", Font.BOLD, 11);
    private static final Font TITLE_FONT = new Font("Tahoma", Font.BOLD, 16);

    private UiUtil() {
    }

    public static void installLookAndFeel() {
        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsClassicLookAndFeel");
        } catch (Exception ignored) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignoredToo) {
                // Keep default look and feel; custom borders still apply.
            }
        }
        UIManager.put("Panel.background", BG);
        UIManager.put("OptionPane.background", BG);
        UIManager.put("OptionPane.messageForeground", LABEL_TEXT);
        UIManager.put("Label.foreground", LABEL_TEXT);
        UIManager.put("Button.foreground", LABEL_TEXT);
        UIManager.put("TextField.selectionBackground", SELECTION_BG);
        UIManager.put("TextArea.selectionBackground", SELECTION_BG);
    }

    private static Border raisedBorder() {
        return BorderFactory.createBevelBorder(
                BevelBorder.RAISED, HIGHLIGHT, LIGHT_SHADOW, SHADOW, DARK_SHADOW);
    }

    private static Border loweredBorder() {
        return BorderFactory.createBevelBorder(
                BevelBorder.LOWERED, SHADOW, LIGHT_SHADOW, HIGHLIGHT, DARK_SHADOW);
    }

    public static Border titledBorder(String title) {
        return BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, HIGHLIGHT, SHADOW),
                title, TitledBorder.LEFT, TitledBorder.TOP, BOLD_FONT, TITLE_START);
    }

    private static void applyButtonState(JButton button) {
        ChangeListener state = (ChangeListener) button.getClientProperty("ui.buttonState");
        if (state == null) {
            state = e -> {
                ButtonModel model = button.getModel();
                if (!button.isEnabled()) {
                    button.setBackground(BG);
                    button.setForeground(SHADOW);
                    button.setBorder(raisedBorder());
                } else if (model.isPressed() || model.isArmed()) {
                    button.setBackground(BUTTON_PRESSED);
                    button.setForeground(LABEL_TEXT);
                    button.setBorder(loweredBorder());
                } else if (model.isRollover() || button.hasFocus()) {
                    button.setBackground(BUTTON_HOVER);
                    button.setForeground(TITLE_START);
                    button.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(ACCENT), raisedBorder()));
                } else {
                    button.setBackground(BUTTON_BG);
                    button.setForeground(LABEL_TEXT);
                    button.setBorder(raisedBorder());
                }
            };
            button.putClientProperty("ui.buttonState", state);
            button.getModel().addChangeListener(state);
            button.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    applyButtonState(button);
                }

                @Override
                public void focusLost(FocusEvent e) {
                    applyButtonState(button);
                }
            });
        }
        state.stateChanged(null);
    }

    public static JPanel basePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return panel;
    }

    public static JButton grayButton(String text) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        button.setFont(UI_FONT);
        button.setFocusPainted(false);
        button.setRolloverEnabled(true);
        button.setOpaque(true);
        button.setBorderPainted(true);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setMargin(new Insets(4, 10, 4, 10));
        applyButtonState(button);
        return button;
    }

    public static JTextField textField(int columns) {
        JTextField field = new JTextField(columns);
        field.setUI(new BasicTextFieldUI());
        field.setBackground(TEXT_BG);
        field.setForeground(LABEL_TEXT);
        field.setCaretColor(LABEL_TEXT);
        field.setSelectionColor(SELECTION_BG);
        field.setFont(UI_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                loweredBorder(), BorderFactory.createEmptyBorder(2, 4, 2, 4)));
        return field;
    }

    public static JTextArea outputArea() {
        JTextArea area = new JTextArea(10, 40);
        area.setUI(new BasicTextAreaUI());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBackground(TEXT_BG);
        area.setForeground(LABEL_TEXT);
        area.setSelectionColor(SELECTION_BG);
        area.setFont(UI_FONT);
        area.setBorder(BorderFactory.createCompoundBorder(
                loweredBorder(), BorderFactory.createEmptyBorder(5, 6, 5, 6)));
        return area;
    }

    public static JScrollPane wrapOutput(JTextArea area, String title) {
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(titledBorder(title));
        scroll.setBackground(BG);
        scroll.getViewport().setBackground(TEXT_BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    public static void appendOutput(JTextArea area, String message) {
        if (message == null) {
            return;
        }
        area.append(message + "\n");
        area.setCaretPosition(area.getDocument().getLength());
    }

    public static GridBagConstraints baseGbc() {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        return c;
    }

    public static void addRow(JPanel panel, GridBagConstraints c, int row, String label, java.awt.Component field) {
        c.gridx = 0;
        c.gridy = row;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel(label), c);

        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, c);
    }

    public static JPanel buttonBar() {
        JPanel panel = new JPanel(new GridLayout(0, 4, 8, 6));
        panel.setBackground(BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, HIGHLIGHT, SHADOW),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        return panel;
    }

    public static void styleWindow(JFrame frame, int width, int height) {
        frame.setSize(width, height);
        frame.setMinimumSize(new Dimension(width, height));
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG);
    }

    public static JPanel titleLabel(String text) {
        JPanel bar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                int w = getWidth();
                int h = getHeight();
                g2.setPaint(new GradientPaint(0, 0, TITLE_START, 0, h, TITLE_END));
                g2.fillRect(0, 0, w, h);
                g2.setColor(HIGHLIGHT);
                g2.fillRect(0, 0, w, 1);
                g2.setColor(DARK_SHADOW);
                g2.fillRect(0, h - 2, w, 2);
                // Small classic 3D window icon
                g2.setColor(HIGHLIGHT);
                g2.fillRect(10, 10, 18, 18);
                g2.setColor(SHADOW);
                g2.drawRect(10, 10, 18, 18);
                g2.setColor(ACCENT);
                g2.fillRect(13, 13, 12, 12);
                g2.setColor(HIGHLIGHT);
                g2.setFont(new Font("Tahoma", Font.BOLD, 10));
                g2.drawString("S", 16, 23);
                g2.dispose();
            }

            @Override
            public Dimension getPreferredSize() {
                Dimension d = super.getPreferredSize();
                return new Dimension(d.width, 44);
            }
        };
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(TITLE_FONT);
        label.setForeground(HIGHLIGHT);
        label.setBorder(BorderFactory.createEmptyBorder(6, 36, 8, 36));
        bar.add(label, BorderLayout.CENTER);
        return bar;
    }

    public static JLabel statusLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(BOLD_FONT);
        label.setForeground(TITLE_START);
        label.setOpaque(true);
        label.setBackground(new Color(232, 240, 254));
        label.setBorder(BorderFactory.createCompoundBorder(
                loweredBorder(), BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        return label;
    }

    public static JLabel footerLabel(String text) {
        JLabel footer = new JLabel(text);
        footer.setFont(new Font("Tahoma", Font.PLAIN, 11));
        footer.setForeground(TITLE_START);
        footer.setOpaque(true);
        footer.setBackground(BG);
        footer.setBorder(BorderFactory.createCompoundBorder(
                loweredBorder(), BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        return footer;
    }
}
