package com.urbanease.model;

public abstract class User {
    protected String userId;
    protected String name;
    protected String phone;
    protected String email;
    protected String password;

    public User(String userId, String name, String phone, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    public boolean checkPassword(String pw) {
        return this.password != null && this.password.equals(pw);
    }

    @Override
    public String toString() {
        return name + " (" + email + ")";
    }
}
