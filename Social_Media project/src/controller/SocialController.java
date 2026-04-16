package controller;

import model.*;
import java.util.*;

public class SocialController {

    public List<User> users = new ArrayList<>();
    public List<FriendRequest> requests = new ArrayList<>();

    // Signup
    public void signup(String name, int age, String dob, String loc, String occ) {
        users.add(new User(name, age, dob, loc, occ));
    }

    // Login
    public User login(String name) {
        for (User u : users) {
            if (u.name.equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }

    // Send Friend Request
    public void sendRequest(User from, User to) {
        FriendRequest fr = new FriendRequest(from, to);
        requests.add(fr);
        to.notifications.add(from.name + " sent you a friend request");
    }

    // Accept Request
    public void acceptRequest(User user) {
        for (FriendRequest fr : requests) {
            if (fr.to == user && fr.status.equals("pending")) {
                fr.status = "accepted";

                user.friends.add(fr.from);
                fr.from.friends.add(user);

                user.notifications.add("You accepted " + fr.from.name);
                fr.from.notifications.add(user.name + " accepted your request");
            }
        }
    }

    // Create Post
    public void createPost(User user, String content) {
        user.posts.add(new Post(content, user));
    }

    // Show Feed
    public void showFeed(User user, Scanner sc) {

        for (User f : user.friends) {

            for (Post p : f.posts) {

                System.out.println("\n" + f.name + ": " + p.content);
                System.out.println("Likes: " + p.likes);

                System.out.println("1.Like  2.Skip");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {
                    likePost(p);
                    System.out.println("Liked!");
                }
            }
        }
    }

    // Like Post
    public void likePost(Post p) {
        p.likes++;
    }

    // Comment Post
    public void commentPost(Post p, String comment) {
        p.comments.add(comment);
    }

    // Show Notifications
    public void showNotifications(User user) {
        for (String n : user.notifications) {
            System.out.println(n);
        }
        user.notifications.clear();
    }
}