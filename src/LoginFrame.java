import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

public class LoginFrame extends JFrame {
    private final AppState state;

    private final JComboBox<String> roleCombo;
    private final JTextField idField;
    private final JTextArea infoArea;

    public LoginFrame(AppState state) {
        super("School Management System - Login");
        this.state = state;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 420);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UiUtil.BG);
        setLayout(new BorderLayout());

        add(UiUtil.titleLabel("School Management System - Login"), BorderLayout.NORTH);

        JPanel center = UiUtil.basePanel();
        center.setLayout(new GridBagLayout());
        GridBagConstraints c = UiUtil.baseGbc();

        roleCombo = new JComboBox<>(new String[]{"Student", "Parent", "OSA", "Instructor", "Admission"});
        idField = UiUtil.textField(22);
        idField.setText(state.getStudent().getStudentId());

        JButton loginBtn = UiUtil.grayButton("Login");
        JButton exitBtn = UiUtil.grayButton("Exit");

        UiUtil.addRow(center, c, 0, "Select Role:", roleCombo);
        UiUtil.addRow(center, c, 1, "ID Number:", idField);

        JPanel buttonRow = UiUtil.buttonBar();
        buttonRow.setBorder(BorderFactory.createEmptyBorder());
        buttonRow.add(loginBtn);
        buttonRow.add(exitBtn);

        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        center.add(buttonRow, c);

        c.gridy = 3;
        c.fill = GridBagConstraints.BOTH;
        c.weighty = 1;
        infoArea = UiUtil.outputArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        center.add(UiUtil.wrapOutput(infoArea, "Sample Accounts (for quick testing)"), c);

        add(center, BorderLayout.CENTER);

        JLabel footer = new JLabel("  Tip: Select a role to auto-fill the sample ID, then click Login.");
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        footer.setOpaque(true);
        footer.setBackground(UiUtil.BG);
        add(footer, BorderLayout.SOUTH);

        roleCombo.addActionListener(e -> fillSelectedRoleId());
        loginBtn.addActionListener(e -> doLogin());
        exitBtn.addActionListener(e -> dispose());

        refreshSampleInfo();
    }

    private void fillSelectedRoleId() {
        String role = (String) roleCombo.getSelectedItem();
        if (role == null) return;
        switch (role) {
            case "Student":
                idField.setText(state.getStudent().getStudentId());
                break;
            case "Parent":
                idField.setText(state.getParent().getParentId());
                break;
            case "OSA":
                idField.setText(state.getOsa().getStaffId());
                break;
            case "Instructor":
                idField.setText(state.getInstructor().getInstructorId());
                break;
            case "Admission":
                idField.setText(state.getAdmission().getAdmissionId());
                break;
            default:
                break;
        }
    }

    private void refreshSampleInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student   : ").append(state.getStudent().getStudentId()).append("  (").append(state.getStudent().getName()).append(")\n");
        sb.append("Parent    : ").append(state.getParent().getParentId()).append("  (").append(state.getParent().getName()).append(")\n");
        sb.append("OSA       : ").append(state.getOsa().getStaffId()).append("  (").append(state.getOsa().getStaffName()).append(")\n");
        sb.append("Instructor: ").append(state.getInstructor().getInstructorId()).append("  (").append(state.getInstructor().getFullName()).append(")\n");
        sb.append("Admission : ").append(state.getAdmission().getAdmissionId()).append("  (").append(state.getAdmission().getProgram()).append(")\n");
        sb.append("\nOnly the selected role's window will open after login.");
        infoArea.setText(sb.toString());
        infoArea.setCaretPosition(0);
    }

    private void doLogin() {
        String role = (String) roleCombo.getSelectedItem();
        String id = idField.getText() == null ? "" : idField.getText().trim();

        if (role == null || id.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a role and enter an ID.", "Login Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        switch (role) {
            case "Student":
                if (id.equals(state.getStudent().getStudentId())) {
                    state.getStudent().login();
                    openRoleFrame(new StudentFrame(state, this));
                } else {
                    showInvalidId();
                }
                break;
            case "Parent":
                if (id.equals(state.getParent().getParentId())) {
                    state.getParent().login();
                    openRoleFrame(new ParentFrame(state, this));
                } else {
                    showInvalidId();
                }
                break;
            case "OSA":
                if (id.equals(state.getOsa().getStaffId())) {
                    state.getOsa().login();
                    openRoleFrame(new OSAFrame(state, this));
                } else {
                    showInvalidId();
                }
                break;
            case "Instructor":
                if (id.equals(state.getInstructor().getInstructorId())) {
                    state.getInstructor().login();
                    openRoleFrame(new InstructorFrame(state, this));
                } else {
                    showInvalidId();
                }
                break;
            case "Admission":
                if (id.equals(state.getAdmission().getAdmissionId())) {
                    state.getAdmission().login();
                    openRoleFrame(new AdmissionFrame(state, this));
                } else {
                    showInvalidId();
                }
                break;
            default:
                showInvalidId();
        }
    }

    private void showInvalidId() {
        javax.swing.JOptionPane.showMessageDialog(this, "Invalid ID for the selected role.", "Login Failed", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

    private void openRoleFrame(JFrame frame) {
        frame.setVisible(true);
        this.setVisible(false);
    }

    public void showLogin() {
        // Reset visible selections but keep generated IDs
        roleCombo.setSelectedItem("Student");
        fillSelectedRoleId();
        refreshSampleInfo();
        setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
            // default LAF
        }
        UIManager.put("Panel.background", UiUtil.BG);
        UIManager.put("OptionPane.background", UiUtil.BG);

        SwingUtilities.invokeLater(() -> {
            AppState state = new AppState();
            LoginFrame loginFrame = new LoginFrame(state);
            loginFrame.setVisible(true);
        });
    }
}
