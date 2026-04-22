package service;

import model.*;
import java.util.Scanner;

public class RentalService {

    Scanner sc = new Scanner(System.in);

    public void startRental(User user) {

        // AGE CHECK
        if (user.getAge() < 18) {
            System.out.println("Access Denied: Age must be 18+");
            return;
        }

        // LICENSE CHECK
        if (!user.hasLicense()) {
            System.out.println("Access Denied: License required");
            return;
        }

        System.out.println("1. Two Wheeler\n2. Four Wheeler");
        int choice = sc.nextInt();

        System.out.println("Enter number of days:");
        int days = sc.nextInt();

        if (choice == 1) {

            System.out.println("Enter type (electric/fuel):");
            String type = sc.next();

            Bike bike = new Bike(days, type);
            bike.calculateBill();

        } else if (choice == 2) {

            System.out.println("Enter seating (4 or 6):");
            int seating = sc.nextInt();

            Car car = new Car(days, seating);
            car.calculateBill();

        } else {
            System.out.println("Invalid Choice");
        }
    }
}