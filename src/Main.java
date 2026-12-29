import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final Student student = new Student(
            IdGenerator.generate(""), "Juan Dela Cruz", "BS Information Technology", "juan.delacruz@school.edu", "09171234567");

    private static final Parent parent = new Parent(
            IdGenerator.generate("P"), "Maria Dela Cruz", student.getStudentId(), "maria.delacruz@email.com", "09179876543");

    private static final OSA osa = new OSA(
            IdGenerator.generate("O"), "Mr. Santos", "Admin", "Office of Student Affairs", "osa@school.edu");

    private static final Instructor instructor = new Instructor(
            "Dr. Ana Reyes", "09170001111", "Computer Studies",
            new ArrayList<>(Arrays.asList("Programming 1", "Data Structures", "Web Development")), 8);

    private static final Admission admission = new Admission(
            IdGenerator.generate("A"),
            new ArrayList<>(Arrays.asList("Form 138", "Birth Certificate", "Good Moral Certificate", "2x2 Photo")),
            "BS Information Technology", 25000.00);

    private static final List<String> announcements = new ArrayList<>();
    private static String lastRequestId = "REQ-1001";
    private static String lastRequestStatus = "Pending";
    private static String lastAppointmentId = "APT-2001";
    private static String lastAppointmentStatus = "Pending";
    private static String lastInquiryId = "INQ-3001";
    private static String lastInquiryStatus = "Pending";

    public static void main(String[] args) {
        announcements.add("Welcome Week starts on Monday. Please check your department bulletin.");
        announcements.add("Enrollment for the next semester is now open.");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    parentMenu();
                    break;
                case 3:
                    osaMenu();
                    break;
                case 4:
                    instructorMenu();
                    break;
                case 5:
                    admissionMenu();
                    break;
                case 6:
                    showAllRecords();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting School Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("==============================================");
        System.out.println("      SIMPLE SCHOOL MANAGEMENT SYSTEM         ");
        System.out.println("==============================================");
        System.out.println("1. Student Menu");
        System.out.println("2. Parent Menu");
        System.out.println("3. OSA (Office of Student Affairs) Menu");
        System.out.println("4. Instructor Menu");
        System.out.println("5. Admission Menu");
        System.out.println("6. Show All Records");
        System.out.println("0. Exit");
        System.out.println("----------------------------------------------");
    }

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Student Menu ---");
            System.out.println("Current student: " + student.getName() + " (" + student.getStudentId() + ")");
            System.out.println("1. Login");
            System.out.println("2. Send Request");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Announcements");
            System.out.println("5. Check Request Status");
            System.out.println("6. View Student Info");
            System.out.println("0. Back");
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    student.login();
                    break;
                case 2:
                    System.out.print("Enter request details: ");
                    String request = scanner.nextLine().trim();
                    if (request.isEmpty()) {
                        System.out.println("Request cannot be empty.");
                    } else {
                        student.sendRequest(request);
                        lastRequestStatus = "Pending";
                        System.out.println("Request ID: " + lastRequestId);
                    }
                    break;
                case 3:
                    System.out.print("Enter appointment purpose: ");
                    String purpose = scanner.nextLine().trim();
                    System.out.print("Enter preferred date (e.g., 2026-05-10): ");
                    String date = scanner.nextLine().trim();
                    if (purpose.isEmpty() || date.isEmpty()) {
                        System.out.println("Purpose and date are required.");
                    } else {
                        student.bookAppointment(purpose, date);
                        lastAppointmentStatus = "Pending";
                        System.out.println("Appointment ID: " + lastAppointmentId);
                    }
                    break;
                case 4:
                    if (announcements.isEmpty()) {
                        System.out.println("No announcements available.");
                    } else {
                        for (String ann : announcements) {
                            student.viewAnnouncement(ann);
                        }
                    }
                    break;
                case 5:
                    student.checkStatus("Request " + lastRequestId, lastRequestStatus);
                    break;
                case 6:
                    System.out.println(student);
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void parentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Parent Menu ---");
            System.out.println("Current parent: " + parent.getName() + " (" + parent.getParentId() + ")");
            System.out.println("1. Login");
            System.out.println("2. Send Inquiry");
            System.out.println("3. Request Meeting");
            System.out.println("4. Read Announcements");
            System.out.println("5. Track Inquiry");
            System.out.println("6. View Parent Info");
            System.out.println("0. Back");
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    parent.login();
                    break;
                case 2:
                    System.out.print("Enter inquiry message: ");
                    String inquiry = scanner.nextLine().trim();
                    if (inquiry.isEmpty()) {
                        System.out.println("Inquiry cannot be empty.");
                    } else {
                        parent.sendInquiry(inquiry);
                        lastInquiryStatus = "Pending";
                        System.out.println("Inquiry ID: " + lastInquiryId);
                    }
                    break;
                case 3:
                    System.out.print("Enter preferred meeting date (e.g., 2026-05-12): ");
                    String date = scanner.nextLine().trim();
                    if (date.isEmpty()) {
                        System.out.println("Date is required.");
                    } else {
                        parent.requestMeeting(date);
                    }
                    break;
                case 4:
                    if (announcements.isEmpty()) {
                        System.out.println("No announcements available.");
                    } else {
                        for (String ann : announcements) {
                            parent.readAnnouncement(ann);
                        }
                    }
                    break;
                case 5:
                    parent.trackInquiry(lastInquiryId, lastInquiryStatus);
                    break;
                case 6:
                    System.out.println(parent);
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void osaMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- OSA Menu ---");
            System.out.println("Current staff: " + osa.getStaffName() + " (" + osa.getRole() + ")");
            System.out.println("1. Post Announcement");
            System.out.println("2. Review Request");
            System.out.println("3. Update Request Status");
            System.out.println("4. Approve Appointment");
            System.out.println("5. Send Reply");
            System.out.println("6. View OSA Staff Info");
            System.out.println("0. Back");
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    System.out.print("Enter announcement message: ");
                    String message = scanner.nextLine().trim();
                    if (message.isEmpty()) {
                        System.out.println("Announcement cannot be empty.");
                    } else {
                        osa.postAnnouncement(message);
                        announcements.add(message);
                    }
                    break;
                case 2:
                    System.out.print("Enter request details to review: ");
                    String details = scanner.nextLine().trim();
                    if (details.isEmpty()) {
                        details = "General student request";
                    }
                    osa.reviewRequest(lastRequestId, details);
                    break;
                case 3:
                    System.out.print("Enter new status (e.g., Approved, In Progress, Completed): ");
                    String status = scanner.nextLine().trim();
                    if (status.isEmpty()) {
                        System.out.println("Status cannot be empty.");
                    } else {
                        lastRequestStatus = osa.updateStatus(lastRequestId, status);
                    }
                    break;
                case 4:
                    osa.approveAppointment(lastAppointmentId, student.getName());
                    lastAppointmentStatus = "Approved";
                    break;
                case 5:
                    System.out.print("Enter recipient name: ");
                    String recipient = scanner.nextLine().trim();
                    System.out.print("Enter reply message: ");
                    String reply = scanner.nextLine().trim();
                    if (recipient.isEmpty() || reply.isEmpty()) {
                        System.out.println("Recipient and message are required.");
                    } else {
                        osa.sendReply(recipient, reply);
                        lastInquiryStatus = "Replied";
                    }
                    break;
                case 6:
                    System.out.println(osa);
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void instructorMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Instructor Menu ---");
            System.out.println("Current instructor: " + instructor.getFullName());
            System.out.println("1. View Schedule");
            System.out.println("2. Set Grades");
            System.out.println("3. Set Attendance");
            System.out.println("4. Mark Exams");
            System.out.println("5. Post Announcement");
            System.out.println("6. View Instructor Info");
            System.out.println("0. Back");
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    instructor.viewSchedule();
                    break;
                case 2:
                    System.out.print("Enter student ID: ");
                    String studentId = scanner.nextLine().trim();
                    System.out.print("Enter subject: ");
                    String subject = scanner.nextLine().trim();
                    double grade = readDouble("Enter grade (0-100): ");
                    if (studentId.isEmpty() || subject.isEmpty()) {
                        System.out.println("Student ID and subject are required.");
                    } else {
                        instructor.setGrades(studentId, subject, grade);
                    }
                    break;
                case 3:
                    System.out.print("Enter student ID: ");
                    String attStudentId = scanner.nextLine().trim();
                    System.out.print("Enter subject: ");
                    String attSubject = scanner.nextLine().trim();
                    System.out.print("Enter attendance status (Present/Absent/Late): ");
                    String status = scanner.nextLine().trim();
                    if (attStudentId.isEmpty() || attSubject.isEmpty() || status.isEmpty()) {
                        System.out.println("Student ID, subject, and status are required.");
                    } else {
                        instructor.setAttendance(attStudentId, attSubject, status);
                    }
                    break;
                case 4:
                    System.out.print("Enter subject: ");
                    String examSubject = scanner.nextLine().trim();
                    System.out.print("Enter exam type (Midterm/Final/Quiz): ");
                    String examType = scanner.nextLine().trim();
                    if (examSubject.isEmpty() || examType.isEmpty()) {
                        System.out.println("Subject and exam type are required.");
                    } else {
                        instructor.markExams(examSubject, examType);
                    }
                    break;
                case 5:
                    System.out.print("Enter announcement message: ");
                    String msg = scanner.nextLine().trim();
                    if (msg.isEmpty()) {
                        System.out.println("Announcement cannot be empty.");
                    } else {
                        instructor.announcements(msg);
                        announcements.add("[Instructor] " + msg);
                    }
                    break;
                case 6:
                    System.out.println(instructor);
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void admissionMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Admission Menu ---");
            System.out.println("Current application: " + admission.getAdmissionId() + " (" + admission.getProgram() + ")");
            System.out.println("1. Verify Requirements");
            System.out.println("2. Accept Application");
            System.out.println("3. Reject Application");
            System.out.println("4. Check Application Status");
            System.out.println("5. Calculate Fee");
            System.out.println("6. View Admission Info");
            System.out.println("0. Back");
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    System.out.println("Enter submitted requirements separated by commas.");
                    System.out.println("Example: Form 138,Birth Certificate,Good Moral Certificate,2x2 Photo");
                    System.out.print("Submitted: ");
                    String line = scanner.nextLine().trim();
                    List<String> submitted = new ArrayList<>();
                    if (!line.isEmpty()) {
                        String[] parts = line.split(",");
                        for (String part : parts) {
                            String trimmed = part.trim();
                            if (!trimmed.isEmpty()) {
                                submitted.add(trimmed);
                            }
                        }
                    }
                    boolean verified = admission.verifyRequirements(submitted);
                    System.out.println("Verification result: " + (verified ? "PASSED" : "FAILED"));
                    break;
                case 2:
                    admission.acceptApplication();
                    break;
                case 3:
                    System.out.print("Enter reason for rejection: ");
                    String reason = scanner.nextLine().trim();
                    if (reason.isEmpty()) {
                        reason = "Incomplete requirements";
                    }
                    admission.rejectApplication(reason);
                    break;
                case 4:
                    admission.checkStatus();
                    break;
                case 5:
                    double discount = readDouble("Enter discount rate (e.g., 0.10 for 10%): ");
                    admission.calculateFee(discount);
                    break;
                case 6:
                    System.out.println(admission);
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void showAllRecords() {
        System.out.println();
        System.out.println("=== System Records ===");
        System.out.println(student);
        System.out.println(parent);
        System.out.println(osa);
        System.out.println(instructor);
        System.out.println(admission);
        System.out.println("Announcements:");
        if (announcements.isEmpty()) {
            System.out.println("  (none)");
        } else {
            for (int i = 0; i < announcements.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + announcements.get(i));
            }
        }
        System.out.println("Last Request: " + lastRequestId + " (" + lastRequestStatus + ")");
        System.out.println("Last Appointment: " + lastAppointmentId + " (" + lastAppointmentStatus + ")");
        System.out.println("Last Inquiry: " + lastInquiryId + " (" + lastInquiryStatus + ")");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a numeric value.");
            }
        }
    }
}
