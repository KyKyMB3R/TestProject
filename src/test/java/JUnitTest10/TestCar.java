package JUnitTest10;
import Test10.Car;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestCar {
    @Test
    void testCar(){
        Car car = new Car("Audi", "RS6", 2020, 6.0D);
        String expectedResult = "Brand: Audi Model: RS6 Year: 2020 Engine capacity: 6.0";
        Assertions.assertEquals(expectedResult, car.displayInfo());
    }
}
