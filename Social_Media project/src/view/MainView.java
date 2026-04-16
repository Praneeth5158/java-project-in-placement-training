package view;

import controller.SocialController;
import model.*;

import java.util.*;

public class MainView {

    Scanner sc = new Scanner(System.in);
    SocialController controller = new SocialController();

    public static void main(String[] args) {
        new MainView().start();
    }

    void start() {
        while (true) {
            System.out.println("\n1.Signup  2.Login  3.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1)
                signup();
            else if (ch == 2)
                login();
            else
                break;
        }
    }

    void signup() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("DOB: ");
        String dob = sc.nextLine();

        System.out.print("Location: ");
        String loc = sc.nextLine();

        System.out.print("Occupation: ");
        String occ = sc.nextLine();

        controller.signup(name, age, dob, loc, occ);
        System.out.println("User created!");
    }

    void login() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        User user = controller.login(name);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        while (true) {
            System.out.println("\n1.Send Request\n2.Accept Requests\n3.Create Post\n4.Feed\n5.Notifications\n6.Logout");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter user name: ");
                String fname = sc.nextLine();

                User f = controller.login(fname);
                if (f != null) {
                    controller.sendRequest(user, f);
                    System.out.println("Request sent!");
                }
            }

            else if (ch == 2) {
                controller.acceptRequest(user);
                System.out.println("Requests accepted!");
            }

            else if (ch == 3) {
                System.out.print("Post: ");
                String post = sc.nextLine();
                controller.createPost(user, post);
            }

            else if (ch == 4) {
                controller.showFeed(user, sc);
            }

            else if (ch == 5) {
                controller.showNotifications(user);
            }

            else
                break;
        }
    }
}