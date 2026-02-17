package com.tailoring.model;

public class Customer {

    private int customer_id;
    private String customer_name;
    private String address;
    private String phone;
 
    // Getters & Setters
    public int getId() {
        return customer_id;
    }
    public void setId(int id) {
        this.customer_id = id;
    }

    public String getName() {
        return customer_name;
    }
    public void setName(String name) {
        this.customer_name = name;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
}
