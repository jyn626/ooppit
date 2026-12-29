import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AppState {
    private final Student student;
    private final Parent parent;
    private final OSA osa;
    private final Instructor instructor;
    private final Admission admission;

    private final List<String> announcements = new ArrayList<>();
    private String lastRequestId = "REQ-1001";
    private String lastRequestStatus = "Pending";
    private String lastAppointmentId = "APT-2001";
    private String lastAppointmentStatus = "Pending";
    private String lastInquiryId = "INQ-3001";
    private String lastInquiryStatus = "Pending";

    public AppState() {
        student = new Student(
                IdGenerator.generate(""), "Juan Dela Cruz", "BS Information Technology",
                "juan.delacruz@school.edu", "09171234567");

        parent = new Parent(
                IdGenerator.generate("P"), "Maria Dela Cruz", student.getStudentId(),
                "maria.delacruz@email.com", "09179876543");

        osa = new OSA(
                IdGenerator.generate("O"), "Mr. Santos", "Admin",
                "Office of Student Affairs", "osa@school.edu");

        instructor = new Instructor(
                IdGenerator.generate("I"), "Dr. Ana Reyes", "09170001111", "Computer Studies",
                new ArrayList<>(Arrays.asList("Programming 1", "Data Structures", "Web Development")), 8);

        admission = new Admission(
                IdGenerator.generate("A"),
                new ArrayList<>(Arrays.asList("Form 138", "Birth Certificate", "Good Moral Certificate", "2x2 Photo")),
                "BS Information Technology", 25000.00);

        announcements.add("Welcome Week starts on Monday. Please check your department bulletin.");
        announcements.add("Enrollment for the next semester is now open.");
    }

    public Student getStudent() {
        return student;
    }

    public Parent getParent() {
        return parent;
    }

    public OSA getOsa() {
        return osa;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public Admission getAdmission() {
        return admission;
    }

    public List<String> getAnnouncements() {
        return announcements;
    }

    public void addAnnouncement(String message) {
        announcements.add(message);
    }

    public String getLastRequestId() {
        return lastRequestId;
    }

    public String getLastRequestStatus() {
        return lastRequestStatus;
    }

    public void setLastRequestStatus(String lastRequestStatus) {
        this.lastRequestStatus = lastRequestStatus;
    }

    public String getLastAppointmentId() {
        return lastAppointmentId;
    }

    public String getLastAppointmentStatus() {
        return lastAppointmentStatus;
    }

    public void setLastAppointmentStatus(String lastAppointmentStatus) {
        this.lastAppointmentStatus = lastAppointmentStatus;
    }

    public String getLastInquiryId() {
        return lastInquiryId;
    }

    public String getLastInquiryStatus() {
        return lastInquiryStatus;
    }

    public void setLastInquiryStatus(String lastInquiryStatus) {
        this.lastInquiryStatus = lastInquiryStatus;
    }
}
