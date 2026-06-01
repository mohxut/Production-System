package com.factory.model;

public class User {
    private String username;
    private Role role;
    private String passwordHash;

    public User(String usernam, String passwordHash, Role role) {
        this.username = this.username;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPasswordHash() {
        return this.passwordHash;
    }

    public Role getRole() {
        return this.role;
    }
}
