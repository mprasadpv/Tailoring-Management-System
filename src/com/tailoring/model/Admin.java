package com.tailoring.model;

public class Admin {
    private String admin_name;
    private String email;
    private String password;

    // getters & setters
    public String getName() { return admin_name; }
    public void setName(String name) { this.admin_name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
