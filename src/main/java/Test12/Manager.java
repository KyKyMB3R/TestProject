package Test12;

public class Manager extends Employee{
    public Manager(String name, boolean isVacationing) {
        super(name, isVacationing);
    }

    @Override
    public String work() {
        return name + " проводит митинги";
    }
}
