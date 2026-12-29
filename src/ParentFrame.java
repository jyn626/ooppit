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

public class ParentFrame extends JFrame {
    private final AppState state;
    private final LoginFrame loginFrame;

    public ParentFrame(AppState state, LoginFrame loginFrame) {
        super("Parent Dashboard");
        this.state = state;
        this.loginFrame = loginFrame;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 540);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UiUtil.BG);
        setLayout(new BorderLayout());

        add(UiUtil.titleLabel("Parent Dashboard"), BorderLayout.NORTH);

        JPanel main = UiUtil.basePanel();
        main.setLayout(new BorderLayout(8, 8));

        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setBackground(UiUtil.PANEL_BG);

        JPanel info = new JPanel(new GridBagLayout());
        info.setBackground(UiUtil.PANEL_BG);
        info.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Account Information"));
        GridBagConstraints ic = UiUtil.baseGbc();
        UiUtil.addRow(info, ic, 0, "Parent ID:", new JLabel(state.getParent().getParentId()));
        UiUtil.addRow(info, ic, 1, "Name:", new JLabel(state.getParent().getName()));
        UiUtil.addRow(info, ic, 2, "Linked Student ID:", new JLabel(state.getParent().getStudentIdLink()));
        UiUtil.addRow(info, ic, 3, "Status:", new JLabel("Logged In"));
        top.add(info, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UiUtil.PANEL_BG);
        form.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Quick Actions (sample values pre-filled)"));
        GridBagConstraints c = UiUtil.baseGbc();

        JTextField inquiryField = UiUtil.textField(28);
        inquiryField.setText("I would like to ask about my child's attendance.");
        JTextField meetingDateField = UiUtil.textField(12);
        meetingDateField.setText("2026-05-12");

        UiUtil.addRow(form, c, 0, "Inquiry Message:", inquiryField);
        UiUtil.addRow(form, c, 1, "Preferred Meeting Date:", meetingDateField);
        top.add(form, BorderLayout.CENTER);

        main.add(top, BorderLayout.NORTH);

        JTextArea output = UiUtil.outputArea();
        output.setText("Welcome, " + state.getParent().getName() + "!\nUse the buttons below to perform actions.\n");
        main.add(UiUtil.wrapOutput(output, "Output"), BorderLayout.CENTER);

        JPanel buttons = UiUtil.buttonBar();
        JButton inquiryBtn = UiUtil.grayButton("Send Inquiry");
        JButton meetingBtn = UiUtil.grayButton("Request Meeting");
        JButton readAnnBtn = UiUtil.grayButton("Read Announcements");
        JButton trackBtn = UiUtil.grayButton("Track Inquiry");
        JButton profileBtn = UiUtil.grayButton("View My Info");
        JButton logoutBtn = UiUtil.grayButton("Logout");
        buttons.add(inquiryBtn);
        buttons.add(meetingBtn);
        buttons.add(readAnnBtn);
        buttons.add(trackBtn);
        buttons.add(profileBtn);
        buttons.add(logoutBtn);
        main.add(buttons, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        JLabel footer = new JLabel("  Logged in as Parent: " + state.getParent().getParentId());
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        footer.setOpaque(true);
        footer.setBackground(UiUtil.BG);
        add(footer, BorderLayout.SOUTH);

        inquiryBtn.addActionListener(e -> {
            String msg = state.getParent().sendInquiry(inquiryField.getText());
            UiUtil.appendOutput(output, msg);
            if (state.getParent().isLoggedIn() && !inquiryField.getText().trim().isEmpty()) {
                state.setLastInquiryStatus("Pending");
                UiUtil.appendOutput(output, "Inquiry ID: " + state.getLastInquiryId() + " | Status: " + state.getLastInquiryStatus());
            }
        });

        meetingBtn.addActionListener(e -> {
            UiUtil.appendOutput(output, state.getParent().requestMeeting(meetingDateField.getText()));
        });

        readAnnBtn.addActionListener(e -> {
            if (state.getAnnouncements().isEmpty()) {
                UiUtil.appendOutput(output, "No announcements available.");
            } else {
                UiUtil.appendOutput(output, "--- Announcements ---");
                for (String ann : state.getAnnouncements()) {
                    UiUtil.appendOutput(output, "- " + state.getParent().readAnnouncement(ann));
                }
            }
        });

        trackBtn.addActionListener(e -> UiUtil.appendOutput(output,
                state.getParent().trackInquiry(state.getLastInquiryId(), state.getLastInquiryStatus())));

        profileBtn.addActionListener(e -> UiUtil.appendOutput(output, state.getParent().toString()));

        logoutBtn.addActionListener(e -> {
            state.getParent().logout();
            dispose();
            loginFrame.showLogin();
        });
    }
}
