package model;

public class Notification {

    public String message;
    public boolean seen = false;

    public Notification(String message) {
        this.message = message;
    }
}