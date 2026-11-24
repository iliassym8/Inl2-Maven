package model;

import org.junit.jupiter.api.Test;
import utilities.GenderType;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerTest {

    //G
    @Test
    void testGetGender() {
        Customer c = new Customer("Mr", "John", "Smith", "Main Street 1",
                "0701234567", "john@example.com", 1, GenderType.MALE);
        assertEquals(GenderType.MALE, c.getGender());
    }

    //G
    @Test
    void testGetMailingName() {
        Customer c = new Customer("Mr", "John", "Smith", "Main Street 1",
                "0701234567", "john@example.com", 1, GenderType.MALE);
        assertEquals("Mr J Smith", c.getMailingName());
    }



}
