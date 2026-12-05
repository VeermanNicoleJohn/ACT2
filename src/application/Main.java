package application;

import interfaces.Serviceable;
import devices.Printer;
import vehicles.Car;
import vehicles.Motorcycle;
import vehicles.Truck;
import vehicles.Vehicle;

public class Main {

    public static void printDetails(Vehicle vehicle) {
        vehicle.displayInfo();
        System.out.println("Age: " + vehicle.calculateAge());
        System.out.println("Vintage: " + vehicle.isVintage());
    }

    public static void serviceItem(Serviceable item) {
        item.service();
    }

    public static void main(String[] args) {
        Car car = new Car("Porsche", "911", 2001, 2);
        Motorcycle bike = new Motorcycle("Ducati", "Monster", 2019, 937);
        Truck truck = new Truck("Volvo", "FH16", 2020, 18.0);
        Printer printer = new Printer();

        System.out.println("=== 1. Vehicle Details ===");
        Vehicle[] vehicles = {car, bike, truck};
        for (Vehicle v : vehicles) {
            printDetails(v);
            System.out.println();
        }

        System.out.println("=== 2. setYear Validation ===");
        System.out.println(car.setYear(2000));
        System.out.println(car.getYear());
        System.out.println(car.setYear(1885));
        System.out.println(car.getYear());
        System.out.println(car.setYear(2027));
        System.out.println(car.getYear());
        System.out.println();

        System.out.println("=== 3. Serviceable Items ===");
        Serviceable[] items = {car, bike, truck, printer};
        for (Serviceable item : items) {
            serviceItem(item);
        }
    }
}
