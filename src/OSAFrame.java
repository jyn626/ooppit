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

public class OSAFrame extends JFrame {
    private final AppState state;
    private final LoginFrame loginFrame;

    public OSAFrame(AppState state, LoginFrame loginFrame) {
        super("OSA Dashboard");
        this.state = state;
        this.loginFrame = loginFrame;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UiUtil.BG);
        setLayout(new BorderLayout());

        add(UiUtil.titleLabel("OSA (Office of Student Affairs) Dashboard"), BorderLayout.NORTH);

        JPanel main = UiUtil.basePanel();
        main.setLayout(new BorderLayout(8, 8));

        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setBackground(UiUtil.PANEL_BG);

        JPanel info = new JPanel(new GridBagLayout());
        info.setBackground(UiUtil.PANEL_BG);
        info.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Account Information"));
        GridBagConstraints ic = UiUtil.baseGbc();
        UiUtil.addRow(info, ic, 0, "Staff ID:", new JLabel(state.getOsa().getStaffId()));
        UiUtil.addRow(info, ic, 1, "Name:", new JLabel(state.getOsa().getStaffName()));
        UiUtil.addRow(info, ic, 2, "Role:", new JLabel(state.getOsa().getRole()));
        UiUtil.addRow(info, ic, 3, "Department:", new JLabel(state.getOsa().getDepartment()));
        top.add(info, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UiUtil.PANEL_BG);
        form.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Quick Actions (sample values pre-filled)"));
        GridBagConstraints c = UiUtil.baseGbc();

        JTextField announcementField = UiUtil.textField(30);
        announcementField.setText("Please claim your IDs at the OSA office.");
        JTextField requestDetailsField = UiUtil.textField(30);
        requestDetailsField.setText("Request for Good Moral Certificate");
        JTextField statusField = UiUtil.textField(12);
        statusField.setText("Approved");
        JTextField recipientField = UiUtil.textField(20);
        recipientField.setText(state.getParent().getName());
        JTextField replyField = UiUtil.textField(30);
        replyField.setText("Your inquiry has been received. We will update you soon.");

        UiUtil.addRow(form, c, 0, "Announcement:", announcementField);
        UiUtil.addRow(form, c, 1, "Request Details:", requestDetailsField);
        UiUtil.addRow(form, c, 2, "New Status:", statusField);
        UiUtil.addRow(form, c, 3, "Reply Recipient:", recipientField);
        UiUtil.addRow(form, c, 4, "Reply Message:", replyField);
        top.add(form, BorderLayout.CENTER);

        main.add(top, BorderLayout.NORTH);

        JTextArea output = UiUtil.outputArea();
        output.setText("Welcome, " + state.getOsa().getStaffName() + "!\nUse the buttons below to manage student concerns.\n");
        main.add(UiUtil.wrapOutput(output, "Output"), BorderLayout.CENTER);

        JPanel buttons = UiUtil.buttonBar();
        JButton postBtn = UiUtil.grayButton("Post Announcement");
        JButton reviewBtn = UiUtil.grayButton("Review Request");
        JButton updateBtn = UiUtil.grayButton("Update Request Status");
        JButton approveBtn = UiUtil.grayButton("Approve Appointment");
        JButton replyBtn = UiUtil.grayButton("Send Reply");
        JButton profileBtn = UiUtil.grayButton("View My Info");
        JButton logoutBtn = UiUtil.grayButton("Logout");
        buttons.add(postBtn);
        buttons.add(reviewBtn);
        buttons.add(updateBtn);
        buttons.add(approveBtn);
        buttons.add(replyBtn);
        buttons.add(profileBtn);
        buttons.add(logoutBtn);
        main.add(buttons, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        JLabel footer = new JLabel("  Logged in as OSA: " + state.getOsa().getStaffId());
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        footer.setOpaque(true);
        footer.setBackground(UiUtil.BG);
        add(footer, BorderLayout.SOUTH);

        postBtn.addActionListener(e -> {
            String msg = announcementField.getText();
            String result = state.getOsa().postAnnouncement(msg);
            UiUtil.appendOutput(output, result);
            if (state.getOsa().isLoggedIn() && msg != null && !msg.trim().isEmpty()) {
                state.addAnnouncement(msg.trim());
            }
        });

        reviewBtn.addActionListener(e -> UiUtil.appendOutput(output,
                state.getOsa().reviewRequest(state.getLastRequestId(), requestDetailsField.getText())));

        updateBtn.addActionListener(e -> {
            String newStatus = statusField.getText();
            String result = state.getOsa().updateStatus(state.getLastRequestId(), newStatus);
            UiUtil.appendOutput(output, result);
            if (state.getOsa().isLoggedIn() && newStatus != null && !newStatus.trim().isEmpty()) {
                state.setLastRequestStatus(newStatus.trim());
            }
        });

        approveBtn.addActionListener(e -> {
            String result = state.getOsa().approveAppointment(state.getLastAppointmentId(), state.getStudent().getName());
            UiUtil.appendOutput(output, result);
            if (state.getOsa().isLoggedIn()) {
                state.setLastAppointmentStatus("Approved");
            }
        });

        replyBtn.addActionListener(e -> {
            String result = state.getOsa().sendReply(recipientField.getText(), replyField.getText());
            UiUtil.appendOutput(output, result);
            if (state.getOsa().isLoggedIn()
                    && recipientField.getText() != null && !recipientField.getText().trim().isEmpty()
                    && replyField.getText() != null && !replyField.getText().trim().isEmpty()) {
                state.setLastInquiryStatus("Replied");
            }
        });

        profileBtn.addActionListener(e -> UiUtil.appendOutput(output, state.getOsa().toString()));

        logoutBtn.addActionListener(e -> {
            state.getOsa().logout();
            dispose();
            loginFrame.showLogin();
        });
    }
}
