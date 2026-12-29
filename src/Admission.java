import java.util.ArrayList;
import java.util.List;

public class Admission {
    private String admissionId;
    private List<String> requirements;
    private String program;
    private String status;
    private double fee;

    public Admission(String admissionId, List<String> requirements, String program, double fee) {
        this.admissionId = admissionId;
        this.requirements = new ArrayList<>(requirements);
        this.program = program;
        this.fee = fee;
        this.status = "Pending";
    }

    public boolean verifyRequirements(List<String> submittedRequirements) {
        System.out.println("Verifying requirements for admission " + admissionId + "...");
        List<String> missing = new ArrayList<>();
        for (String req : requirements) {
            if (!submittedRequirements.contains(req)) {
                missing.add(req);
            }
        }

        if (missing.isEmpty()) {
            System.out.println("All requirements verified for admission " + admissionId + ".");
            return true;
        } else {
            System.out.println("Missing requirements: " + missing);
            return false;
        }
    }

    public void acceptApplication() {
        this.status = "Accepted";
        System.out.println("Application " + admissionId + " for program " + program + " has been accepted.");
    }

    public void rejectApplication(String reason) {
        this.status = "Rejected";
        System.out.println("Application " + admissionId + " for program " + program + " has been rejected. Reason: " + reason);
    }

    public String checkStatus() {
        System.out.println("Admission " + admissionId + " status: " + status);
        return status;
    }

    public double calculateFee(double discountRate) {
        if (discountRate < 0) {
            discountRate = 0;
        }
        if (discountRate > 1) {
            discountRate = 1;
        }
        double total = fee - (fee * discountRate);
        System.out.println("Calculated fee for " + program + " (discount " + (discountRate * 100) + "%): " + total);
        return total;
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

    @Override
    public String toString() {
        return "Admission{" +
                "admissionId='" + admissionId + '\'' +
                ", requirements=" + requirements +
                ", program='" + program + '\'' +
                ", status='" + status + '\'' +
                ", fee=" + fee +
                '}';
    }
}
