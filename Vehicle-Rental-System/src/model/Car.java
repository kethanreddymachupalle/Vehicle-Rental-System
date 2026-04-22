package model;

public class Car extends Vehicle {

    private int seating;

    public Car(int days, int seating) {
        super(days);
        this.seating = seating;
    }

    @Override
    public void calculateBill() {

        int rate = 0;

        if (seating == 4) {
            rate = 4000;
        } else if (seating == 6) {
            rate = 5500;
        } else {
            System.out.println("Only 4 and 6 seating available!");
            return;
        }

        int total = rate * days;

        System.out.println("Car Seating: " + seating);
        System.out.println("Days: " + days);
        System.out.println("Total Bill: ₹" + total);
    }
}