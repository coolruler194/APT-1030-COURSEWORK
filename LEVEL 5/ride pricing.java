import java.util.Scanner;

class Ride {
    double baseFare = 200;
    double costPerKm = 50;

    double calculateFare(double distance) {
        return baseFare + (distance * costPerKm);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ride ride = new Ride();

        System.out.print("Enter distance: ");
        double distance = sc.nextDouble();

        System.out.println("Total Fare: " + ride.calculateFare(distance));
    }
}