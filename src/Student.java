public class Student {
    private String studentId;
    private String name;
    private String course;
    private String email;
    private String contactNumber;
    private boolean loggedIn;

    public Student(String studentId, String name, String course, String email, String contactNumber) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.email = email;
        this.contactNumber = contactNumber;
        this.loggedIn = false;
    }

    public String login() {
        if (studentId != null && !studentId.isEmpty()) {
            loggedIn = true;
            return "Login successful. Welcome, " + name + " (Student ID: " + studentId + ").";
        }
        return "Login failed: invalid student ID.";
    }

    public void logout() {
        loggedIn = false;
    }

    public String sendRequest(String request) {
        if (!loggedIn) {
            return "Please log in before sending a request.";
        }
        if (request == null || request.trim().isEmpty()) {
            return "Request cannot be empty.";
        }
        return "Student " + name + " sent request: " + request.trim();
    }

    public String bookAppointment(String purpose, String date) {
        if (!loggedIn) {
            return "Please log in before booking an appointment.";
        }
        if (purpose == null || purpose.trim().isEmpty() || date == null || date.trim().isEmpty()) {
            return "Purpose and date are required.";
        }
        return "Student " + name + " booked an appointment for '" + purpose.trim() + "' on " + date.trim() + ".";
    }

    public String viewAnnouncement(String announcement) {
        return "Announcement for " + name + ": " + announcement;
    }

    public String checkStatus(String requestType, String status) {
        return "Status of " + requestType + " for " + name + ": " + status;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getEmail() {
        return email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId
                + "\nName: " + name
                + "\nCourse: " + course
                + "\nEmail: " + email
                + "\nContact Number: " + contactNumber
                + "\nLogged In: " + (loggedIn ? "Yes" : "No");
    }
}
