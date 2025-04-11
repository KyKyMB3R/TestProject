package JUnitTest12;

import Test12.CompanyStructure;
import Test12.Designer;
import Test12.Developer;
import Test12.Manager;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CompanyStructureTest {

    @Test
    void testCompanyStructureAddEmployee() {
        CompanyStructure company = new CompanyStructure();
        Manager manager = new Manager("Анна", false);
        Developer developer = new Developer("Игорь", false, manager);
        Designer designer = new Designer("Катя", false);

        company.addEmployee(manager);
        company.addEmployee(developer);
        company.addEmployee(designer);
    }

    @Test
    public void testCountDesigners() {
        CompanyStructure company = new CompanyStructure();
        Designer designer1 = new Designer("Катя", false);
        Designer designer2 = new Designer("Вася", false);

        company.addEmployee(designer1);
        company.addEmployee(designer2);

        int count = company.countDesigners();
        assertEquals(2, count);
    }

    @Test
    public void testGetDevelopersByManager_returnsDevelopersUnderGivenManager() {
        CompanyStructure company = new CompanyStructure();
        Manager manager = new Manager("Анна", false);
        Developer developer = new Developer("Игорь", false, manager);

        company.addEmployee(manager);
        company.addEmployee(developer);

        List<String> developers = company.getDevelopersByManager(manager);
        assertEquals(1, developers.size());
        assertEquals("Игорь", developers.get(0));
    }
    @Test
    public void testSimulateWorkingDay() {
        CompanyStructure company = new CompanyStructure();
        Manager manager = new Manager("Анна", false);
        Developer developer = new Developer("Игорь", false, manager);
        company.addEmployee(manager);
        company.addEmployee(developer);
        assertEquals("[Анна проводит митинги, Игорь пишет код]", String.valueOf(company.simulateWorkingDay()));

    }
}
