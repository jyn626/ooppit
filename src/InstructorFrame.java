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

public class InstructorFrame extends JFrame {
    private final AppState state;
    private final LoginFrame loginFrame;

    public InstructorFrame(AppState state, LoginFrame loginFrame) {
        super("Instructor Dashboard");
        this.state = state;
        this.loginFrame = loginFrame;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 620);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UiUtil.BG);
        setLayout(new BorderLayout());

        add(UiUtil.titleLabel("Instructor Dashboard"), BorderLayout.NORTH);

        JPanel main = UiUtil.basePanel();
        main.setLayout(new BorderLayout(8, 8));

        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setBackground(UiUtil.PANEL_BG);

        JPanel info = new JPanel(new GridBagLayout());
        info.setBackground(UiUtil.PANEL_BG);
        info.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Account Information"));
        GridBagConstraints ic = UiUtil.baseGbc();
        UiUtil.addRow(info, ic, 0, "Instructor ID:", new JLabel(state.getInstructor().getInstructorId()));
        UiUtil.addRow(info, ic, 1, "Name:", new JLabel(state.getInstructor().getFullName()));
        UiUtil.addRow(info, ic, 2, "Department:", new JLabel(state.getInstructor().getDepartment()));
        UiUtil.addRow(info, ic, 3, "Subjects:", new JLabel(String.join(", ", state.getInstructor().getAssignedSubjects())));
        top.add(info, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UiUtil.PANEL_BG);
        form.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Quick Actions (sample values pre-filled)"));
        GridBagConstraints c = UiUtil.baseGbc();

        JTextField studentIdField = UiUtil.textField(15);
        studentIdField.setText(state.getStudent().getStudentId());
        JTextField subjectField = UiUtil.textField(20);
        subjectField.setText("Programming 1");
        JTextField gradeField = UiUtil.textField(8);
        gradeField.setText("92");
        JTextField attendanceField = UiUtil.textField(10);
        attendanceField.setText("Present");
        JTextField examTypeField = UiUtil.textField(10);
        examTypeField.setText("Midterm");
        JTextField announcementField = UiUtil.textField(30);
        announcementField.setText("Quiz tomorrow. Please review Chapter 3.");

        UiUtil.addRow(form, c, 0, "Student ID:", studentIdField);
        UiUtil.addRow(form, c, 1, "Subject:", subjectField);
        UiUtil.addRow(form, c, 2, "Grade (0-100):", gradeField);
        UiUtil.addRow(form, c, 3, "Attendance:", attendanceField);
        UiUtil.addRow(form, c, 4, "Exam Type:", examTypeField);
        UiUtil.addRow(form, c, 5, "Announcement:", announcementField);
        top.add(form, BorderLayout.CENTER);

        main.add(top, BorderLayout.NORTH);

        JTextArea output = UiUtil.outputArea();
        output.setText("Welcome, " + state.getInstructor().getFullName() + "!\nUse the buttons below to manage class records.\n");
        main.add(UiUtil.wrapOutput(output, "Output"), BorderLayout.CENTER);

        JPanel buttons = UiUtil.buttonBar();
        JButton scheduleBtn = UiUtil.grayButton("View Schedule");
        JButton gradeBtn = UiUtil.grayButton("Set Grade");
        JButton attendanceBtn = UiUtil.grayButton("Set Attendance");
        JButton examBtn = UiUtil.grayButton("Mark Exams");
        JButton announceBtn = UiUtil.grayButton("Post Announcement");
        JButton profileBtn = UiUtil.grayButton("View My Info");
        JButton logoutBtn = UiUtil.grayButton("Logout");
        buttons.add(scheduleBtn);
        buttons.add(gradeBtn);
        buttons.add(attendanceBtn);
        buttons.add(examBtn);
        buttons.add(announceBtn);
        buttons.add(profileBtn);
        buttons.add(logoutBtn);
        main.add(buttons, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        JLabel footer = new JLabel("  Logged in as Instructor: " + state.getInstructor().getInstructorId());
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        footer.setOpaque(true);
        footer.setBackground(UiUtil.BG);
        add(footer, BorderLayout.SOUTH);

        scheduleBtn.addActionListener(e -> UiUtil.appendOutput(output, state.getInstructor().viewSchedule()));

        gradeBtn.addActionListener(e -> {
            try {
                double grade = Double.parseDouble(gradeField.getText().trim());
                UiUtil.appendOutput(output, state.getInstructor().setGrades(studentIdField.getText(), subjectField.getText(), grade));
            } catch (NumberFormatException ex) {
                UiUtil.appendOutput(output, "Invalid grade. Please enter a numeric value.");
            }
        });

        attendanceBtn.addActionListener(e -> UiUtil.appendOutput(output,
                state.getInstructor().setAttendance(studentIdField.getText(), subjectField.getText(), attendanceField.getText())));

        examBtn.addActionListener(e -> UiUtil.appendOutput(output,
                state.getInstructor().markExams(subjectField.getText(), examTypeField.getText())));

        announceBtn.addActionListener(e -> {
            String msg = announcementField.getText();
            String result = state.getInstructor().announcements(msg);
            UiUtil.appendOutput(output, result);
            if (state.getInstructor().isLoggedIn() && msg != null && !msg.trim().isEmpty()) {
                state.addAnnouncement("[Instructor] " + msg.trim());
            }
        });

        profileBtn.addActionListener(e -> UiUtil.appendOutput(output, state.getInstructor().toString()));

        logoutBtn.addActionListener(e -> {
            state.getInstructor().logout();
            dispose();
            loginFrame.showLogin();
        });
    }
}
