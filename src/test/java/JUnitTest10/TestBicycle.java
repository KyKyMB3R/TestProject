package JUnitTest10;
import Test10.Bicycle;
import Test10.Car;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestBicycle {
    @Test
    void testBicycle(){
        Bicycle bicycle = new Bicycle("Trek", "Corolla", 2020, 52);
        String expectedResult = "Brand: Trek Model: Corolla Year: 2020 Speeds: 52";
        Assertions.assertEquals(expectedResult, bicycle.displayInfo());
    }
}
