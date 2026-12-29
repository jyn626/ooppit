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

    public void login() {
        if (studentId != null && !studentId.isEmpty()) {
            loggedIn = true;
            System.out.println(name + " (Student ID: " + studentId + ") logged in successfully.");
        } else {
            System.out.println("Login failed: invalid student ID.");
        }
    }

    public void sendRequest(String request) {
        if (!loggedIn) {
            System.out.println("Please log in before sending a request.");
            return;
        }
        System.out.println("Student " + name + " sent request: " + request);
    }

    public void bookAppointment(String purpose, String date) {
        if (!loggedIn) {
            System.out.println("Please log in before booking an appointment.");
            return;
        }
        System.out.println("Student " + name + " booked an appointment for '" + purpose + "' on " + date + ".");
    }

    public void viewAnnouncement(String announcement) {
        System.out.println("Announcement for " + name + ": " + announcement);
    }

    public void checkStatus(String requestType, String status) {
        System.out.println("Status of " + requestType + " for " + name + ": " + status);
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
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", course='" + course + '\'' +
                ", email='" + email + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                '}';
    }
}
