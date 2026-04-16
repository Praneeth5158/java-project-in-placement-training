package model;

public class FriendRequest {

    public User from;
    public User to;
    public String status; // pending, accepted, reject

    public FriendRequest(User from, User to) {
        this.from = from;
        this.to = to;
        this.status = "pending";
    }
}