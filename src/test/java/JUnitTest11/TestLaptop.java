package JUnitTest11;

import Test11.Laptop;
import Test11.Smartphone;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestLaptop {
    @Test
    void testUseDevice() throws Exception {
        Laptop laptop = new Laptop("MacBook");
        laptop.useDevice();
        assertEquals(7000, laptop.getCurrentCharge());
    }

    @Test
    void testUseDeviceNotEnoughCharge() {
        Laptop laptop = new Laptop("MacBook");
        Exception exception = assertThrows(Exception.class, () -> {
            for (int i = 0; i < 11; i++) {
                laptop.useDevice();
            }
        });
        assertEquals("MacBook the battery is low, charge your device.", exception.getMessage());
    }

    @Test
    void testChargeDevice() throws Exception {
        Laptop laptop = new Laptop("MacBook");
        laptop.useDevice();
        laptop.chargeDevice();
        assertEquals(8000, laptop.getCurrentCharge());
    }

    @Test
    void testGetCurrentCharge() {
        Laptop laptop = new Laptop("MacBook");
        assertEquals(8000, laptop.getCurrentCharge());
    }

}
