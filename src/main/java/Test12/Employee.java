package Test12;

public abstract class Employee {
    String name;
    boolean isVacationing;
    public Employee(String name, boolean isVacationing) {
        this.name = name;
        this.isVacationing = isVacationing;
    }

    public boolean isVacationing() {
        return isVacationing;
    }

    public String getName() {
        return name;
    }

    public abstract String work();
}

