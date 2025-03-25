package Test11;

abstract class BatteryDevice {
    protected String name;
    protected int batteryCapacity;  // Общая емкость аккумулятора
    protected int currentCharge;    // Текущий заряд

    public BatteryDevice(String name) {
        this.name = name;
        this.batteryCapacity = getBatteryCapacity();
        this.currentCharge = this.batteryCapacity;
    }

    protected abstract int getBatteryCapacity();

    protected abstract int getBatteryConsumption();

    protected abstract String performAction();

    public String useDevice() throws Exception {
        if (currentCharge < getBatteryConsumption()) {
            throw new Exception(name + " the battery is low, charge your device.");
        }
        currentCharge -= getBatteryConsumption();
        return performAction();
    }

    public void chargeDevice() {
        currentCharge = batteryCapacity;
    }

    public int getCurrentCharge() {
        return currentCharge;
    }
}
