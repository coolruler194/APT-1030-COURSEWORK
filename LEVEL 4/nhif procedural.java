import java.util.Scanner;

public class NHIF {
    static double calculateClaim(double amount) {
        return amount * 0.9;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        System.out.print("Enter policy number: ");
        String policy = sc.nextLine();

        System.out.print("Enter claim amount: ");
        double amount = sc.nextDouble();

        double claim = calculateClaim(amount);

        System.out.println("Patient: " + name);
        System.out.println("Policy Number: " + policy);
        System.out.println("Claim Amount: " + claim);
    }
}