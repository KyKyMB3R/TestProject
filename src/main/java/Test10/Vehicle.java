package Test10;

abstract class Vehicle {
    String brand;
    int year;
    String model;

    public Vehicle(String brand, String model, int year) {
        this.model = model;
        this.brand = brand;
        this.year = year;
    }

    abstract String displayInfo();
}
