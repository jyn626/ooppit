public class Parent {
    private String parentId;
    private String name;
    private String studentIdLink;
    private String email;
    private String contactNumber;
    private boolean loggedIn;

    public Parent(String parentId, String name, String studentIdLink, String email, String contactNumber) {
        this.parentId = parentId;
        this.name = name;
        this.studentIdLink = studentIdLink;
        this.email = email;
        this.contactNumber = contactNumber;
        this.loggedIn = false;
    }

    public String login() {
        if (parentId != null && !parentId.isEmpty()) {
            loggedIn = true;
            return "Login successful. Welcome, " + name + " (Parent ID: " + parentId + ").";
        }
        return "Login failed: invalid parent ID.";
    }

    public void logout() {
        loggedIn = false;
    }

    public String sendInquiry(String inquiry) {
        if (!loggedIn) {
            return "Please log in before sending an inquiry.";
        }
        if (inquiry == null || inquiry.trim().isEmpty()) {
            return "Inquiry cannot be empty.";
        }
        return "Parent " + name + " sent inquiry regarding student " + studentIdLink + ": " + inquiry.trim();
    }

    public String requestMeeting(String preferredDate) {
        if (!loggedIn) {
            return "Please log in before requesting a meeting.";
        }
        if (preferredDate == null || preferredDate.trim().isEmpty()) {
            return "Preferred date is required.";
        }
        return "Parent " + name + " requested a meeting on " + preferredDate.trim() + " for student " + studentIdLink + ".";
    }

    public String readAnnouncement(String announcement) {
        return "Parent " + name + " read announcement: " + announcement;
    }

    public String trackInquiry(String inquiryId, String status) {
        return "Inquiry " + inquiryId + " status for " + name + ": " + status;
    }

    public String getParentId() {
        return parentId;
    }

    public String getName() {
        return name;
    }

    public String getStudentIdLink() {
        return studentIdLink;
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
        return "Parent ID: " + parentId
                + "\nName: " + name
                + "\nLinked Student ID: " + studentIdLink
                + "\nEmail: " + email
                + "\nContact Number: " + contactNumber
                + "\nLogged In: " + (loggedIn ? "Yes" : "No");
    }
}
