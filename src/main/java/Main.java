import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
*Entry point of the application. Initializes store and handles user login/signup.
*/
public class Main {
    public static void main(String[] args) {
        Authmanager auth = new Authmanager();
        User currentUser = (User) auth.loginOrSignup();        

        System.out.println("\n-=-=-=-=-=-=-=-= WELCOME TO ORDR -=-=-=-=-=--");
        System.out.println("Current time: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("Hello, " + currentUser.getUsername() + "! Let's start shopping");

        Store store = new Store(currentUser.getUsername());
        store.showMenu();
    }
}