package Test12;

import java.util.ArrayList;
import java.util.List;

public class CompanyStructure {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public List<String> simulateWorkingDay() {
        List<String> result = new ArrayList<>();
        for (Employee e : employees) {
            if (!e.isVacationing()) {
                result.add(e.work());
            }
        }
        return result;
    }

    public int countDesigners() {
        int count = 0;
        for (Employee e : employees) {
            if (e instanceof Designer) {
                count++;
            }
        }
        return count;
    }

    public List<String> getDevelopersByManager(Manager manager) {
        List<String> devs = new ArrayList<>();
        for (Employee e : employees) {
            if (e instanceof Developer) {
                Developer d = (Developer) e;
                if (d.getManager().equals(manager)) {
                    devs.add(d.getName());
                }
            }
        }
        return devs;
    }

    public static void main(String[] args) {
        CompanyStructure company = new CompanyStructure();
        Manager manager = new Manager("Анна", false);
        Developer developer = new Developer("Игорь", false, manager);
        company.addEmployee(manager);
        company.addEmployee(developer);
        String a = String.valueOf(company.simulateWorkingDay());

        System.out.println(a);
    }
}
