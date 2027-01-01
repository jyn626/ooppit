import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Insets;

public final class UiUtil {
    public static final Color BG = new Color(212, 208, 200);
    public static final Color PANEL_BG = new Color(212, 208, 200);
    public static final Color TEXT_BG = Color.WHITE;

    private UiUtil() {
    }

    public static JPanel basePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return panel;
    }

    public static JButton grayButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(225, 225, 225));
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        return button;
    }

    public static JTextField textField(int columns) {
        JTextField field = new JTextField(columns);
        field.setBackground(TEXT_BG);
        field.setFont(new Font("SansSerif", Font.PLAIN, 12));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(2, 4, 2, 4)));
        return field;
    }

    public static JTextArea outputArea() {
        JTextArea area = new JTextArea(10, 40);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBackground(TEXT_BG);
        area.setFont(new Font("SansSerif", Font.PLAIN, 12));
        area.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        return area;
    }

    public static JScrollPane wrapOutput(JTextArea area, String title) {
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), title));
        scroll.getViewport().setBackground(TEXT_BG);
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
        panel.setBackground(PANEL_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(6, 0, 0, 0)));
        return panel;
    }

    public static void styleWindow(JFrame frame, int width, int height) {
        frame.setSize(width, height);
        frame.setMinimumSize(new Dimension(width, height));
        frame.setLocationRelativeTo(null);
    }

    public static JLabel titleLabel(String text) {
        JLabel title = new JLabel(text, JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        title.setOpaque(true);
        title.setBackground(BG);
        return title;
    }
}
