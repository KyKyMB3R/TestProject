package Test12;

public class Developer extends Employee{
    private Manager manager;

    public Developer(String name, boolean isVacationing, Manager manager) {
        super(name, isVacationing);
        this.manager = manager;
    }

    public Manager getManager() {
        return manager;
    }

    @Override
    public String work() {
        return name + " пишет код";
    }
}
