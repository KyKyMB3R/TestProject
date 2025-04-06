package Test12;

public class Designer extends Employee{
    public Designer(String name, boolean isVacationing){
        super(name, isVacationing);
    }
    @Override
    public String work() {
        return name + " рисует интерфейсы";
    }
}
