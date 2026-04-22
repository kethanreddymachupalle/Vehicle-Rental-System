package model;

public abstract class Vehicle {

    protected int days;

    public Vehicle(int days) {
        this.days = days;
    }

    public abstract void calculateBill();
}