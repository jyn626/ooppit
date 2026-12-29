import java.util.ArrayList;
import java.util.List;

public class Admission {
    private String admissionId;
    private List<String> requirements;
    private String program;
    private String status;
    private double fee;
    private boolean loggedIn;

    public Admission(String admissionId, List<String> requirements, String program, double fee) {
        this.admissionId = admissionId;
        this.requirements = new ArrayList<>(requirements);
        this.program = program;
        this.fee = fee;
        this.status = "Pending";
        this.loggedIn = false;
    }

    public String login() {
        if (admissionId != null && !admissionId.isEmpty()) {
            loggedIn = true;
            return "Login successful. Admission account " + admissionId + " is now active.";
        }
        return "Login failed: invalid admission ID.";
    }

    public void logout() {
        loggedIn = false;
    }

    public String verifyRequirements(List<String> submittedRequirements) {
        if (!loggedIn) {
            return "Please log in before verifying requirements.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Verifying requirements for admission ").append(admissionId).append("...\n");
        List<String> missing = new ArrayList<>();
        for (String req : requirements) {
            if (!submittedRequirements.contains(req)) {
                missing.add(req);
            }
        }

        if (missing.isEmpty()) {
            sb.append("Result: PASSED. All requirements verified.");
        } else {
            sb.append("Result: FAILED. Missing requirements: ").append(missing);
        }
        return sb.toString();
    }

    public String acceptApplication() {
        if (!loggedIn) {
            return "Please log in before accepting applications.";
        }
        this.status = "Accepted";
        return "Application " + admissionId + " for program " + program + " has been accepted.";
    }

    public String rejectApplication(String reason) {
        if (!loggedIn) {
            return "Please log in before rejecting applications.";
        }
        if (reason == null || reason.trim().isEmpty()) {
            reason = "Incomplete requirements";
        }
        this.status = "Rejected";
        return "Application " + admissionId + " for program " + program + " has been rejected. Reason: " + reason.trim();
    }

    public String checkStatus() {
        return "Admission " + admissionId + " status: " + status;
    }

    public String calculateFee(double discountRate) {
        if (discountRate < 0) {
            discountRate = 0;
        }
        if (discountRate > 1) {
            discountRate = 1;
        }
        double total = fee - (fee * discountRate);
        return "Program: " + program
                + "\nBase Fee: " + fee
                + "\nDiscount: " + (discountRate * 100) + "%"
                + "\nTotal Fee: " + total;
    }

    public String getAdmissionId() {
        return admissionId;
    }

    public List<String> getRequirements() {
        return requirements;
    }

    public String getProgram() {
        return program;
    }

    public String getStatus() {
        return status;
    }

    public double getFee() {
        return fee;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    @Override
    public String toString() {
        return "Admission ID: " + admissionId
                + "\nRequirements: " + requirements
                + "\nProgram: " + program
                + "\nStatus: " + status
                + "\nFee: " + fee
                + "\nLogged In: " + (loggedIn ? "Yes" : "No");
    }
}
