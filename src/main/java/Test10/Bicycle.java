package Test10;

public class Bicycle extends Vehicle {
    int speeds;

    public Bicycle(String brand, String model, int year, int speeds) {
        super(brand, model, year);
        this.speeds = speeds;
    }

    @Override
    public String displayInfo() {
        return "Brand: " + brand + " Model: " + model + " Year: " + year + " Speeds: " + speeds;
    }
}
