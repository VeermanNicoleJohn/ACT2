package vehicles;

import interfaces.Serviceable;

public class Car extends Vehicle implements Serviceable {
    private int numberOfDoors;

    public Car(String brand, String model, int year, int numberOfDoors) {
        super(brand, model, year);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    protected void displaySpecificInfo() {
        System.out.println("Doors: " + numberOfDoors);
    }

    @Override
    public void service() {
        System.out.println(getBrand() + " " + getModel() + ": Change oil and check brakes.");
    }
}
