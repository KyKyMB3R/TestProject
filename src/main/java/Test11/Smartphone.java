package Test11;

public class Smartphone extends BatteryDevice {
    public Smartphone(String name) {
        super(name);
    }

    @Override
    protected int getBatteryCapacity() {
        return 5000;
    }

    @Override
    protected int getBatteryConsumption() {
        return 500;
    }

    @Override
    protected String performAction() {
        return name + " start a call.";
    }
}