public class OSA {
    private String staffId;
    private String staffName;
    private String role; // Admin/Staff
    private String department;
    private String email;

    public OSA(String staffId, String staffName, String role, String department, String email) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.role = role;
        this.department = department;
        this.email = email;
    }

    public void postAnnouncement(String message) {
        System.out.println("[OSA Announcement by " + staffName + "]: " + message);
    }

    public void reviewRequest(String requestId, String details) {
        System.out.println("OSA staff " + staffName + " reviewed request " + requestId + ": " + details);
    }

    public String updateStatus(String requestId, String newStatus) {
        System.out.println("OSA staff " + staffName + " updated request " + requestId + " status to: " + newStatus);
        return newStatus;
    }

    public void approveAppointment(String appointmentId, String studentName) {
        System.out.println("OSA staff " + staffName + " approved appointment " + appointmentId + " for student " + studentName + ".");
    }

    public void sendReply(String recipient, String message) {
        System.out.println("OSA staff " + staffName + " sent reply to " + recipient + ": " + message);
    }

    public String getStaffId() {
        return staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public String getRole() {
        return role;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "OSA{" +
                "staffId='" + staffId + '\'' +
                ", staffName='" + staffName + '\'' +
                ", role='" + role + '\'' +
                ", department='" + department + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
