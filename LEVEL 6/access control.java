import java.util.Scanner;

public class AccessControl {

    static void checkAccess(String role) throws Exception {
        if (!role.equals("Doctor")) {
            throw new Exception("Access Denied");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter role: ");
            String role = sc.nextLine();

            checkAccess(role);
            System.out.println("Access Granted");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}