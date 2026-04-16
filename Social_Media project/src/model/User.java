package model;

import java.util.*;

public class User {

    public String name;
    public int age;
    public String dob;
    public String location;
    public String occupation;

    public List<User> friends = new ArrayList<>();
    public List<User> requests = new ArrayList<>();
    public List<Post> posts = new ArrayList<>();
    public List<String> notifications = new ArrayList<>();

    public User(String name, int age, String dob, String location, String occupation) {
        this.name = name;
        this.age = age;
        this.dob = dob;
        this.location = location;
        this.occupation = occupation;
    }
}