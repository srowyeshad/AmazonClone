import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles login and signup for users.
 */
public class Authmanager {
    private final ArrayList<User> users = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Prompts user to login or signup.
     *
     * @return logged in User
     */
    public User loginOrSignup() {
        System.out.println("==================================");
        System.out.println("   WELCOME TO ORDR LOGIN MENU  ");
        System.out.println("==================================");

        System.out.println("Do you want to:");
        System.out.println("1. Login");
        System.out.println("2. Sign Up");
        System.out.print("Choose option: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        switch (choice) {
            case 1 -> {
                return login();
            }
            case 2 -> {
                return signup();
            }
            default -> {
                System.out.println("Invalid option. Try again.");
                return loginOrSignup();
            }
        }
    }

    private User login() {
        System.out.print("Username: ");
        String uname = scanner.nextLine();
        System.out.print("Password: ");
        String pwd = scanner.nextLine();

        for (User u : users) {
            if (u.getUsername().equals(uname) && u.checkPassword(pwd)) {
                System.out.println("Login successful! Welcome back, " + uname + "!");
                return u;
            }
        }
        System.out.println("Login failed. Try again.");
        return loginOrSignup();
    }

    private User signup() {
        System.out.print("Choose a username: ");
        String uname = scanner.nextLine();
        for (User u : users) {
            if (u.getUsername().equals(uname)) {
                System.out.println("Username already exists. Try a different one.");
                return signup();
            }
        }
        System.out.print("Choose a password: ");
        String pwd = scanner.nextLine();

        User newUser = new User(uname, pwd);
        users.add(newUser);
        System.out.println("Signup successful! Welcome, " + uname + "!");
        return newUser;
    }
}