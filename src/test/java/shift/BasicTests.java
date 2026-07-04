package shift;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.github.tavi.shiftc.ShiftCalendarBase;


public class BasicTests {
    
    @Test
    public void basicTest() {
        final ShiftCalendarBase base = new ShiftCalendarBase(
            LocalDate.parse("2026-07-06").toEpochDay(), 
            5, 2
        );
        assertTrue(base.test("2026-07-06"));
        assertTrue(base.test("2026-07-08"));
        assertFalse(base.test("2026-07-11"));
    }

    @Test
    public void negativeTest() {
        final ShiftCalendarBase base = new ShiftCalendarBase(
            LocalDate.parse("2026-07-06").toEpochDay(), 
            5, 2
        );
        assertTrue(base.test("2026-07-06"));
        assertFalse(base.test("2026-07-05"));
    }

    @Test
    public void loopedTest() {
        final long today = LocalDate.now().toEpochDay();
        final ShiftCalendarBase base = new ShiftCalendarBase(
            LocalDate.now().toEpochDay(), 
            2, 2
        );
        for (int i = 0; i < 100; i++) {
            final boolean expected = (i / 2) % 2 == 0;
            assertEquals(expected, base.test(today + i));
        }
    }

}
