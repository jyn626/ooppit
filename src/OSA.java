public class OSA {
    private String staffId;
    private String staffName;
    private String role; // Admin/Staff
    private String department;
    private String email;
    private boolean loggedIn;

    public OSA(String staffId, String staffName, String role, String department, String email) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.role = role;
        this.department = department;
        this.email = email;
        this.loggedIn = false;
    }

    public String login() {
        if (staffId != null && !staffId.isEmpty()) {
            loggedIn = true;
            return "Login successful. Welcome, " + staffName + " (OSA ID: " + staffId + ").";
        }
        return "Login failed: invalid staff ID.";
    }

    public void logout() {
        loggedIn = false;
    }

    public String postAnnouncement(String message) {
        if (!loggedIn) {
            return "Please log in before posting an announcement.";
        }
        if (message == null || message.trim().isEmpty()) {
            return "Announcement message cannot be empty.";
        }
        return "[OSA Announcement by " + staffName + "]: " + message.trim();
    }

    public String reviewRequest(String requestId, String details) {
        if (!loggedIn) {
            return "Please log in before reviewing requests.";
        }
        if (details == null || details.trim().isEmpty()) {
            details = "General student request";
        }
        return "OSA staff " + staffName + " reviewed request " + requestId + ": " + details.trim();
    }

    public String updateStatus(String requestId, String newStatus) {
        if (!loggedIn) {
            return "Please log in before updating status.";
        }
        if (newStatus == null || newStatus.trim().isEmpty()) {
            return "Status cannot be empty.";
        }
        return "Request " + requestId + " status updated to: " + newStatus.trim() + " (by " + staffName + ")";
    }

    public String approveAppointment(String appointmentId, String studentName) {
        if (!loggedIn) {
            return "Please log in before approving appointments.";
        }
        return "OSA staff " + staffName + " approved appointment " + appointmentId + " for student " + studentName + ".";
    }

    public String sendReply(String recipient, String message) {
        if (!loggedIn) {
            return "Please log in before sending replies.";
        }
        if (recipient == null || recipient.trim().isEmpty() || message == null || message.trim().isEmpty()) {
            return "Recipient and message are required.";
        }
        return "OSA staff " + staffName + " sent reply to " + recipient.trim() + ": " + message.trim();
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

    public boolean isLoggedIn() {
        return loggedIn;
    }

    @Override
    public String toString() {
        return "Staff ID: " + staffId
                + "\nName: " + staffName
                + "\nRole: " + role
                + "\nDepartment: " + department
                + "\nEmail: " + email
                + "\nLogged In: " + (loggedIn ? "Yes" : "No");
    }
}
