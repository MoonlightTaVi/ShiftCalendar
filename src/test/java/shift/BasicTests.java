package shift;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.github.tavi.shiftc.core.ShiftCalendarBase;


/** Basic application logic tests. */
public class BasicTests {
    
    @Test
    public void basicTest() {
        final ShiftCalendarBase base = new ShiftCalendarBase(
            LocalDate.parse("2026-07-06").toEpochDay(), 
            5, 2
        );
        assertTrue(base.test("2026-07-06"));    // Monday
        assertTrue(base.test("2026-07-08"));    // Wednesday
        assertFalse(base.test("2026-07-11"));   // Saturday
    }

    @Test
    public void negativeTest() {
        final ShiftCalendarBase base = new ShiftCalendarBase(
            LocalDate.parse("2026-07-06").toEpochDay(), 
            5, 2
        );
        assertTrue(base.test("2026-07-06"));    // Modnay
        assertFalse(base.test("2026-07-05"));   // Sunday (the day before)
    }

    @Test
    public void loopedTest() {
        final long today = LocalDate.now().toEpochDay();
        final ShiftCalendarBase base = new ShiftCalendarBase(
            LocalDate.now().toEpochDay(), 
            2, 2
        );
        // Each odd couple of days  = work
        // Each even couple of days = day off
        for (int i = 0; i < 100; i++) {
            final boolean expected = (i / 2) % 2 == 0;
            assertEquals(expected, base.test(today + i));
        }
    }

}
