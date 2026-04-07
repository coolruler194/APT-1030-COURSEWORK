class Patient {
    String name;
    String policyNumber;

    Patient(String name, String policyNumber) {
        this.name = name;
        this.policyNumber = policyNumber;
    }

    double calculateClaim(double amount) {
        return amount * 0.9;
    }
}

public class Main {
    public static void main(String[] args) {
        Patient p = new Patient("John Doe", "NHIF123");
        System.out.println("Claim Amount: " + p.calculateClaim(10000));
    }
}