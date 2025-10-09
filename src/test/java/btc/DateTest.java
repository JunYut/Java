package btc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DateTest {

    @Test
    public void testValidDate() {
        Date date = new Date("2023-10-05");
        assertTrue(date.valid, "Date should be valid");
        assertEquals(2023, date.year, "Year should be 2023");
        assertEquals(10, date.month, "Month should be 10");
        assertEquals(5, date.day, "Day should be 5");
    }

    @Test
    public void testInvalidDateFormat() {
        Date date = new Date("2023/10/05");
        assertFalse(date.valid, "Date should be invalid due to incorrect format");
    }

    @Test
    public void testInvalidMonth() {
        Date date = new Date("2023-13-05");
        assertFalse(date.valid, "Date should be invalid due to invalid month");
    }

    @Test
    public void testInvalidDay() {
        Date date = new Date("2023-02-30");
        assertFalse(date.valid, "Date should be invalid due to invalid day");
    }

    @Test
    public void testEquals() {
        Date date1 = new Date("2023-10-05");
        Date date2 = new Date("2023-10-05");
        assertTrue(date1.equals(date2), "Dates should be equal");
    }

    @Test
    public void testNotEquals() {
        Date date1 = new Date("2023-10-05");
        Date date2 = new Date("2023-10-06");
        assertFalse(date1.equals(date2), "Dates should not be equal");
    }
}
