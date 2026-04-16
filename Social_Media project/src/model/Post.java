package model;

import java.util.*;

public class Post {

    public String content;
    public User author;
    public int likes = 0;
    public List<String> comments = new ArrayList<>();

    public Post(String content, User author) {
        this.content = content;
        this.author = author;
    }
}