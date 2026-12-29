import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Instructor {
    private String fullName;
    private String contact;
    private String department;
    private List<String> assignedSubjects;
    private int yearsOfExperience;
    private Map<String, Double> gradeBook;
    private Map<String, String> attendanceRecord;

    public Instructor(String fullName, String contact, String department, List<String> assignedSubjects, int yearsOfExperience) {
        this.fullName = fullName;
        this.contact = contact;
        this.department = department;
        this.assignedSubjects = new ArrayList<>(assignedSubjects);
        this.yearsOfExperience = yearsOfExperience;
        this.gradeBook = new HashMap<>();
        this.attendanceRecord = new HashMap<>();
    }

    public void viewSchedule() {
        System.out.println("Schedule for Instructor " + fullName + " (" + department + "):");
        if (assignedSubjects.isEmpty()) {
            System.out.println("  No assigned subjects.");
            return;
        }
        for (int i = 0; i < assignedSubjects.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + assignedSubjects.get(i) + " - Mon/Wed/Fri 9:00 AM (sample schedule)");
        }
    }

    public void setGrades(String studentId, String subject, double grade) {
        String key = studentId + " - " + subject;
        gradeBook.put(key, grade);
        System.out.println("Instructor " + fullName + " set grade for " + key + ": " + grade);
    }

    public void setAttendance(String studentId, String subject, String status) {
        String key = studentId + " - " + subject;
        attendanceRecord.put(key, status);
        System.out.println("Instructor " + fullName + " marked attendance for " + key + ": " + status);
    }

    public void markExams(String subject, String examType) {
        System.out.println("Instructor " + fullName + " marked " + examType + " exams for " + subject + ".");
    }

    public void announcements(String message) {
        System.out.println("[Instructor Announcement by " + fullName + "]: " + message);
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

    @Override
    public String toString() {
        return "Instructor{" +
                "fullName='" + fullName + '\'' +
                ", contact='" + contact + '\'' +
                ", department='" + department + '\'' +
                ", assignedSubjects=" + assignedSubjects +
                ", yearsOfExperience=" + yearsOfExperience +
                '}';
    }
}
