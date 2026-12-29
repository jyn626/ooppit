import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.List;

public class AdmissionFrame extends JFrame {
    private final AppState state;
    private final LoginFrame loginFrame;
    private final JLabel statusValueLabel;

    public AdmissionFrame(AppState state, LoginFrame loginFrame) {
        super("Admission Dashboard");
        this.state = state;
        this.loginFrame = loginFrame;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UiUtil.BG);
        setLayout(new BorderLayout());

        add(UiUtil.titleLabel("Admission Dashboard"), BorderLayout.NORTH);

        JPanel main = UiUtil.basePanel();
        main.setLayout(new BorderLayout(8, 8));

        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setBackground(UiUtil.PANEL_BG);

        JPanel info = new JPanel(new GridBagLayout());
        info.setBackground(UiUtil.PANEL_BG);
        info.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Application Information"));
        GridBagConstraints ic = UiUtil.baseGbc();
        statusValueLabel = new JLabel(state.getAdmission().getStatus());
        UiUtil.addRow(info, ic, 0, "Admission ID:", new JLabel(state.getAdmission().getAdmissionId()));
        UiUtil.addRow(info, ic, 1, "Program:", new JLabel(state.getAdmission().getProgram()));
        UiUtil.addRow(info, ic, 2, "Base Fee:", new JLabel(String.valueOf(state.getAdmission().getFee())));
        UiUtil.addRow(info, ic, 3, "Requirements:", new JLabel(String.join(", ", state.getAdmission().getRequirements())));
        UiUtil.addRow(info, ic, 4, "Status:", statusValueLabel);
        top.add(info, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UiUtil.PANEL_BG);
        form.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Quick Actions (sample values pre-filled)"));
        GridBagConstraints c = UiUtil.baseGbc();

        JTextField submittedField = UiUtil.textField(35);
        submittedField.setText("Form 138, Birth Certificate, Good Moral Certificate, 2x2 Photo");
        JTextField reasonField = UiUtil.textField(25);
        reasonField.setText("Incomplete requirements");
        JTextField discountField = UiUtil.textField(8);
        discountField.setText("0.10");

        UiUtil.addRow(form, c, 0, "Submitted Requirements (comma-separated):", submittedField);
        UiUtil.addRow(form, c, 1, "Rejection Reason:", reasonField);
        UiUtil.addRow(form, c, 2, "Discount Rate (e.g. 0.10):", discountField);
        top.add(form, BorderLayout.CENTER);

        main.add(top, BorderLayout.NORTH);

        JTextArea output = UiUtil.outputArea();
        output.setText("Welcome to Admission processing.\nUse the buttons below to process the application.\n");
        main.add(UiUtil.wrapOutput(output, "Output"), BorderLayout.CENTER);

        JPanel buttons = UiUtil.buttonBar();
        JButton verifyBtn = UiUtil.grayButton("Verify Requirements");
        JButton acceptBtn = UiUtil.grayButton("Accept Application");
        JButton rejectBtn = UiUtil.grayButton("Reject Application");
        JButton statusBtn = UiUtil.grayButton("Check Status");
        JButton feeBtn = UiUtil.grayButton("Calculate Fee");
        JButton profileBtn = UiUtil.grayButton("View Admission Info");
        JButton logoutBtn = UiUtil.grayButton("Logout");
        buttons.add(verifyBtn);
        buttons.add(acceptBtn);
        buttons.add(rejectBtn);
        buttons.add(statusBtn);
        buttons.add(feeBtn);
        buttons.add(profileBtn);
        buttons.add(logoutBtn);
        main.add(buttons, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        JLabel footer = new JLabel("  Logged in as Admission: " + state.getAdmission().getAdmissionId());
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        footer.setOpaque(true);
        footer.setBackground(UiUtil.BG);
        add(footer, BorderLayout.SOUTH);

        verifyBtn.addActionListener(e -> UiUtil.appendOutput(output, state.getAdmission().verifyRequirements(parseCsv(submittedField.getText()))));

        acceptBtn.addActionListener(e -> {
            UiUtil.appendOutput(output, state.getAdmission().acceptApplication());
            statusValueLabel.setText(state.getAdmission().getStatus());
        });

        rejectBtn.addActionListener(e -> {
            UiUtil.appendOutput(output, state.getAdmission().rejectApplication(reasonField.getText()));
            statusValueLabel.setText(state.getAdmission().getStatus());
        });

        statusBtn.addActionListener(e -> {
            UiUtil.appendOutput(output, state.getAdmission().checkStatus());
            statusValueLabel.setText(state.getAdmission().getStatus());
        });

        feeBtn.addActionListener(e -> {
            try {
                double discount = Double.parseDouble(discountField.getText().trim());
                UiUtil.appendOutput(output, state.getAdmission().calculateFee(discount));
            } catch (NumberFormatException ex) {
                UiUtil.appendOutput(output, "Invalid discount rate. Please enter a numeric value (e.g., 0.10).");
            }
        });

        profileBtn.addActionListener(e -> UiUtil.appendOutput(output, state.getAdmission().toString()));

        logoutBtn.addActionListener(e -> {
            state.getAdmission().logout();
            dispose();
            loginFrame.showLogin();
        });
    }

    private List<String> parseCsv(String text) {
        List<String> result = new ArrayList<>();
        if (text == null || text.trim().isEmpty()) {
            return result;
        }
        String[] parts = text.split(",");
        for (String part : parts) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                result.add(trimmed);
            }
        }
        return result;
    }
}
