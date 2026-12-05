package devices;

import interfaces.Serviceable;

public class Printer implements Serviceable {

    @Override
    public void service() {
        System.out.println("Printer: Replace the ink cartridge and clear any paper jams.");
    }
}
