import java.util.Scanner;

public class Sacco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        double total = 0;

        for (int i = 0; i < 6; i++) {
            System.out.print("Month " + (i + 1) + " contribution: ");
            double contribution = sc.nextDouble();
            total += contribution;
        }

        System.out.println("Total Savings: " + total);

        sc.close();
    }
}