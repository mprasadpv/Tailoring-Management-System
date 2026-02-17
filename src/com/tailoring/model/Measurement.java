package com.tailoring.model;

public class Measurement {

    private int measurement_id;
    private double chest;
    private double waist;
    private double hip;
    private double shoulder;
    private double sleeve_length;
    private int customer_id;

    public int getCustomerId() {
        return customer_id;
    }

    public void setCustomerId(int customerId) {
        this.customer_id = customerId;
    }

    public int getmeasurement_id() {
        return measurement_id;
    }
    public void setmeasurement_id(int measurement_id) {
        this.measurement_id = measurement_id;
    }

    public double getChest() {
        return chest;
    }
    public void setChest(double chest) {
        this.chest = chest;
    }

    public double getWaist() {
        return waist;
    }
    public void setWaist(double waist) {
        this.waist = waist;
    }

    public double getHip() {
        return hip;
    }
    public void setHip(double hip) {
        this.hip = hip;
    }

    public double getShoulder() {
        return shoulder;
    }
    public void setShoulder(double shoulder) {
        this.shoulder = shoulder;
    }

    public double getSleeve() {
        return sleeve_length;
    }
    public void setSleeve(double sleeve) {
        this.sleeve_length = sleeve;
    }
}
