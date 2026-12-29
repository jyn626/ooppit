import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

public class StudentFrame extends JFrame {
    private final AppState state;
    private final LoginFrame loginFrame;

    public StudentFrame(AppState state, LoginFrame loginFrame) {
        super("Student Dashboard");
        this.state = state;
        this.loginFrame = loginFrame;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 560);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UiUtil.BG);
        setLayout(new BorderLayout());

        add(UiUtil.titleLabel("Student Dashboard"), BorderLayout.NORTH);

        JPanel main = UiUtil.basePanel();
        main.setLayout(new BorderLayout(8, 8));

        // Top info + form
        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setBackground(UiUtil.PANEL_BG);

        JPanel info = new JPanel(new GridBagLayout());
        info.setBackground(UiUtil.PANEL_BG);
        info.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Account Information"));
        GridBagConstraints ic = UiUtil.baseGbc();
        UiUtil.addRow(info, ic, 0, "Student ID:", new JLabel(state.getStudent().getStudentId()));
        UiUtil.addRow(info, ic, 1, "Name:", new JLabel(state.getStudent().getName()));
        UiUtil.addRow(info, ic, 2, "Course:", new JLabel(state.getStudent().getCourse()));
        UiUtil.addRow(info, ic, 3, "Status:", new JLabel("Logged In"));
        top.add(info, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UiUtil.PANEL_BG);
        form.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Quick Actions (sample values pre-filled)"));
        GridBagConstraints c = UiUtil.baseGbc();

        JTextField requestField = UiUtil.textField(28);
        requestField.setText("Request for Good Moral Certificate");
        JTextField purposeField = UiUtil.textField(28);
        purposeField.setText("Consultation regarding enrollment");
        JTextField dateField = UiUtil.textField(12);
        dateField.setText("2026-05-10");

        UiUtil.addRow(form, c, 0, "Request Message:", requestField);
        UiUtil.addRow(form, c, 1, "Appointment Purpose:", purposeField);
        UiUtil.addRow(form, c, 2, "Appointment Date:", dateField);
        top.add(form, BorderLayout.CENTER);

        main.add(top, BorderLayout.NORTH);

        JTextArea output = UiUtil.outputArea();
        output.setText("Welcome, " + state.getStudent().getName() + "!\nUse the buttons below to perform actions.\n");
        main.add(UiUtil.wrapOutput(output, "Output"), BorderLayout.CENTER);

        JPanel buttons = UiUtil.buttonBar();
        JButton sendRequestBtn = UiUtil.grayButton("Send Request");
        JButton bookBtn = UiUtil.grayButton("Book Appointment");
        JButton viewAnnBtn = UiUtil.grayButton("View Announcements");
        JButton checkBtn = UiUtil.grayButton("Check Request Status");
        JButton profileBtn = UiUtil.grayButton("View My Info");
        JButton logoutBtn = UiUtil.grayButton("Logout");
        buttons.add(sendRequestBtn);
        buttons.add(bookBtn);
        buttons.add(viewAnnBtn);
        buttons.add(checkBtn);
        buttons.add(profileBtn);
        buttons.add(logoutBtn);
        main.add(buttons, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        JLabel footer = new JLabel("  Logged in as Student: " + state.getStudent().getStudentId());
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        footer.setOpaque(true);
        footer.setBackground(UiUtil.BG);
        add(footer, BorderLayout.SOUTH);

        sendRequestBtn.addActionListener(e -> {
            String msg = state.getStudent().sendRequest(requestField.getText());
            UiUtil.appendOutput(output, msg);
            if (state.getStudent().isLoggedIn() && !requestField.getText().trim().isEmpty()) {
                state.setLastRequestStatus("Pending");
                UiUtil.appendOutput(output, "Request ID: " + state.getLastRequestId() + " | Status: " + state.getLastRequestStatus());
            }
        });

        bookBtn.addActionListener(e -> {
            String msg = state.getStudent().bookAppointment(purposeField.getText(), dateField.getText());
            UiUtil.appendOutput(output, msg);
            if (state.getStudent().isLoggedIn() && !purposeField.getText().trim().isEmpty() && !dateField.getText().trim().isEmpty()) {
                state.setLastAppointmentStatus("Pending");
                UiUtil.appendOutput(output, "Appointment ID: " + state.getLastAppointmentId() + " | Status: " + state.getLastAppointmentStatus());
            }
        });

        viewAnnBtn.addActionListener(e -> {
            if (state.getAnnouncements().isEmpty()) {
                UiUtil.appendOutput(output, "No announcements available.");
            } else {
                UiUtil.appendOutput(output, "--- Announcements ---");
                for (String ann : state.getAnnouncements()) {
                    UiUtil.appendOutput(output, "- " + state.getStudent().viewAnnouncement(ann));
                }
            }
        });

        checkBtn.addActionListener(e -> UiUtil.appendOutput(output,
                state.getStudent().checkStatus("Request " + state.getLastRequestId(), state.getLastRequestStatus())));

        profileBtn.addActionListener(e -> UiUtil.appendOutput(output, state.getStudent().toString()));

        logoutBtn.addActionListener(e -> {
            state.getStudent().logout();
            dispose();
            loginFrame.showLogin();
        });
    }
}
