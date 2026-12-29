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

    public void login() {
        if (parentId != null && !parentId.isEmpty()) {
            loggedIn = true;
            System.out.println(name + " (Parent ID: " + parentId + ") logged in successfully.");
        } else {
            System.out.println("Login failed: invalid parent ID.");
        }
    }

    public void sendInquiry(String inquiry) {
        if (!loggedIn) {
            System.out.println("Please log in before sending an inquiry.");
            return;
        }
        System.out.println("Parent " + name + " sent inquiry regarding student " + studentIdLink + ": " + inquiry);
    }

    public void requestMeeting(String preferredDate) {
        if (!loggedIn) {
            System.out.println("Please log in before requesting a meeting.");
            return;
        }
        System.out.println("Parent " + name + " requested a meeting on " + preferredDate + " for student " + studentIdLink + ".");
    }

    public void readAnnouncement(String announcement) {
        System.out.println("Parent " + name + " read announcement: " + announcement);
    }

    public void trackInquiry(String inquiryId, String status) {
        System.out.println("Inquiry " + inquiryId + " status for " + name + ": " + status);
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
        return "Parent{" +
                "parentId='" + parentId + '\'' +
                ", name='" + name + '\'' +
                ", studentIdLink='" + studentIdLink + '\'' +
                ", email='" + email + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                '}';
    }
}
