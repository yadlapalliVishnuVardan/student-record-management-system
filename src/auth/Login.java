package auth;

import java.util.Scanner;

import service.LoginService;
import ui.Menu;

public class Login {

    Scanner sc = new Scanner(System.in);
    LoginService service = new LoginService();

    public void start() {

        System.out.println("==================================");
        System.out.println("      ADMIN LOGIN");
        System.out.println("==================================");

        System.out.print("Username : ");
        String username = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        if (service.login(username, password)) {

            System.out.println("\n✅ Login Successful!\n");

            Menu menu = new Menu();
            menu.showMenu();

        } else {

            System.out.println("\n❌ Invalid Username or Password!");

        }
    }
}