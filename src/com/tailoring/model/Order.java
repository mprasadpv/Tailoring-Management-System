package com.tailoring.model;

public class Order {

    private String order_date;
    private String delivery_date;
    private double total_price;
    private double advance_paid;
    private double remaining_amount;
    private String order_status;
    private int customerId;

    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getOrderDate() { return order_date; }
    public void setOrderDate(String order_date) { this.order_date = order_date; }

    public String getDeliveryDate() { return delivery_date; }
    public void setDeliveryDate(String delivery_date) { this.delivery_date = delivery_date; }

    public double getTotalPrice() { return total_price; }
    public void setTotalPrice(double total_price) { this.total_price = total_price; }

    public double getAdvancePaid() { return advance_paid; }
    public void setAdvancePaid(double advance_paid) { this.advance_paid = advance_paid; }

    public double getBalance() { return remaining_amount; }
    public void setBalance(double balance) { this.remaining_amount = balance; }

    public String getStatus() { return order_status; }
    public void setStatus(String order_status) { this.order_status = order_status; }
}
