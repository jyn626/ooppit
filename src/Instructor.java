import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Instructor {
    private String instructorId;
    private String fullName;
    private String contact;
    private String department;
    private List<String> assignedSubjects;
    private int yearsOfExperience;
    private Map<String, Double> gradeBook;
    private Map<String, String> attendanceRecord;
    private boolean loggedIn;

    public Instructor(String instructorId, String fullName, String contact, String department, List<String> assignedSubjects, int yearsOfExperience) {
        this.instructorId = instructorId;
        this.fullName = fullName;
        this.contact = contact;
        this.department = department;
        this.assignedSubjects = new ArrayList<>(assignedSubjects);
        this.yearsOfExperience = yearsOfExperience;
        this.gradeBook = new HashMap<>();
        this.attendanceRecord = new HashMap<>();
        this.loggedIn = false;
    }

    public String login() {
        if (instructorId != null && !instructorId.isEmpty()) {
            loggedIn = true;
            return "Login successful. Welcome, " + fullName + " (Instructor ID: " + instructorId + ").";
        }
        return "Login failed: invalid instructor ID.";
    }

    public void logout() {
        loggedIn = false;
    }

    public String viewSchedule() {
        if (!loggedIn) {
            return "Please log in before viewing schedule.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Schedule for Instructor ").append(fullName).append(" (").append(department).append("):\n");
        if (assignedSubjects.isEmpty()) {
            sb.append("  No assigned subjects.");
            return sb.toString();
        }
        for (int i = 0; i < assignedSubjects.size(); i++) {
            sb.append("  ").append(i + 1).append(". ").append(assignedSubjects.get(i))
                    .append(" - Mon/Wed/Fri 9:00 AM (sample schedule)");
            if (i < assignedSubjects.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String setGrades(String studentId, String subject, double grade) {
        if (!loggedIn) {
            return "Please log in before setting grades.";
        }
        if (studentId == null || studentId.trim().isEmpty() || subject == null || subject.trim().isEmpty()) {
            return "Student ID and subject are required.";
        }
        String key = studentId.trim() + " - " + subject.trim();
        gradeBook.put(key, grade);
        return "Instructor " + fullName + " set grade for " + key + ": " + grade;
    }

    public String setAttendance(String studentId, String subject, String status) {
        if (!loggedIn) {
            return "Please log in before setting attendance.";
        }
        if (studentId == null || studentId.trim().isEmpty()
                || subject == null || subject.trim().isEmpty()
                || status == null || status.trim().isEmpty()) {
            return "Student ID, subject, and status are required.";
        }
        String key = studentId.trim() + " - " + subject.trim();
        attendanceRecord.put(key, status.trim());
        return "Instructor " + fullName + " marked attendance for " + key + ": " + status.trim();
    }

    public String markExams(String subject, String examType) {
        if (!loggedIn) {
            return "Please log in before marking exams.";
        }
        if (subject == null || subject.trim().isEmpty() || examType == null || examType.trim().isEmpty()) {
            return "Subject and exam type are required.";
        }
        return "Instructor " + fullName + " marked " + examType.trim() + " exams for " + subject.trim() + ".";
    }

    public String announcements(String message) {
        if (!loggedIn) {
            return "Please log in before posting announcements.";
        }
        if (message == null || message.trim().isEmpty()) {
            return "Announcement message cannot be empty.";
        }
        return "[Instructor Announcement by " + fullName + "]: " + message.trim();
    }

    public String getInstructorId() {
        return instructorId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContact() {
        return contact;
    }

    public String getDepartment() {
        return department;
    }

    public List<String> getAssignedSubjects() {
        return assignedSubjects;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public Map<String, Double> getGradeBook() {
        return gradeBook;
    }

    public Map<String, String> getAttendanceRecord() {
        return attendanceRecord;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    @Override
    public String toString() {
        return "Instructor ID: " + instructorId
                + "\nName: " + fullName
                + "\nContact: " + contact
                + "\nDepartment: " + department
                + "\nAssigned Subjects: " + assignedSubjects
                + "\nYears of Experience: " + yearsOfExperience
                + "\nLogged In: " + (loggedIn ? "Yes" : "No");
    }
}
