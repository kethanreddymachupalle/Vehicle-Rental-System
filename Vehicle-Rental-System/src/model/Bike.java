package model;

public class Bike extends Vehicle {

    private String type; // electric or fuel

    public Bike(int days, String type) {
        super(days);
        this.type = type;
    }

    @Override
    public void calculateBill() {
        int rate = type.equalsIgnoreCase("electric") ? 2000 : 1500;
        int total = rate * days;

        System.out.println("Bike Type: " + type);
        System.out.println("Days: " + days);
        System.out.println("Total Bill: ₹" + total);
    }
}