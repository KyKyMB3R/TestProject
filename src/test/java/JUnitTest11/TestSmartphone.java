package JUnitTest11;

import Test11.Smartphone;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestSmartphone {
    @Test
    void testUseDevice() throws Exception {
        Smartphone phone = new Smartphone("iPhone 13");
        phone.useDevice();
        assertEquals(4500, phone.getCurrentCharge());
    }

    @Test
    void testUseDeviceNotEnoughCharge() {
        Smartphone phone = new Smartphone("iPhone 13");
        Exception exception = assertThrows(Exception.class, () -> {
            for (int i = 0; i < 11; i++) {
                phone.useDevice();
            }
        });
        assertEquals("iPhone 13 the battery is low, charge your device.", exception.getMessage());
    }

    @Test
    void testChargeDevice() throws Exception {
        Smartphone phone = new Smartphone("iPhone 13");
        phone.useDevice();
        phone.chargeDevice();
        assertEquals(5000, phone.getCurrentCharge());
    }

    @Test
    void testGetCurrentCharge() {
        Smartphone phone = new Smartphone("iPhone 13");
        assertEquals(5000, phone.getCurrentCharge());
    }

}