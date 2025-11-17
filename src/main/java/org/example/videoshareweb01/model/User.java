package org.example.videoshareweb01.model;

public class User {
    private String username;
    private String password; // stored as bcrypt hash

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
