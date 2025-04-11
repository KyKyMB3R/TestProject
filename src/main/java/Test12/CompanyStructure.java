package Test12;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
        List<String> developers = employees.stream()
                .filter(employers -> employers instanceof Developer)
                .map(employers -> (Developer) employers)
                .filter(developer -> developer.getManager().equals(manager))
                .map(Developer::getName)
                .collect(Collectors.toList());

            return developers;
        }
}

