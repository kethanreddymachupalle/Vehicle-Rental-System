package ui;

import model.User;
import dao.UserDAO;
import service.RentalService;
import java.util.Scanner;

public class LoginPage {

    public void login() {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== LOGIN =====");

        System.out.print("Username: ");
        String username = sc.next();

        System.out.print("Mobile: ");
        String mobile = sc.next();

        System.out.print("Email: ");
        String email = sc.next();

        System.out.print("Age: ");
        int age = sc.nextInt();

        System.out.print("Do you have license (true/false): ");
        boolean license = sc.nextBoolean();

        User user = new User(username, mobile, email, age, license);

        UserDAO dao = new UserDAO();
        dao.insertUser(user);

        RentalService service = new RentalService();
        service.startRental(user);
    }
}