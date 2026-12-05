package vehicles;

import interfaces.Serviceable;

public class Motorcycle extends Vehicle implements Serviceable {
    private int engineCC;

    public Motorcycle(String brand, String model, int year, int engineCC) {
        super(brand, model, year);
        this.engineCC = engineCC;
    }

    @Override
    protected void displaySpecificInfo() {
        System.out.println("Engine: " + engineCC + " cc");
    }

    @Override
    public void service() {
        System.out.println(getBrand() + " " + getModel() + ": Lubricate chain and check tire pressure.");
    }
}
