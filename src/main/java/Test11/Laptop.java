package Test11;

public class Laptop extends BatteryDevice {
    public Laptop(String name) {
        super(name);
    }

    @Override
    protected int getBatteryCapacity() {
        return 8000;
    }

    @Override
    protected int getBatteryConsumption() {
        return 1000;
    }

    @Override
    protected String performAction() {
        return name + " call 911.";
    }
}
