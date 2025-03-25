package Test10;

public class Car extends Vehicle {
    Double engineCapacity;

    public Car(String brand, String model, int year, Double engineCapacity) {
        super(brand, model, year);
        this.engineCapacity = engineCapacity;
    }

    @Override
    public String displayInfo() {
        return "Brand: " + brand + " Model: " + model + " Year: " + year + " Engine capacity: " + engineCapacity;
    }

}
