package vehicles;

import interfaces.Serviceable;

public class Truck extends Vehicle implements Serviceable {
    private double loadCapacityTons;

    public Truck(String brand, String model, int year, double loadCapacityTons) {
        super(brand, model, year);
        this.loadCapacityTons = loadCapacityTons;
    }

    @Override
    protected void displaySpecificInfo() {
        System.out.println("Load Capacity: " + loadCapacityTons + " tons");
    }

    @Override
    public void service() {
        System.out.println(getBrand() + " " + getModel() + ": Inspect cargo bed and check tire wear.");
    }
}
