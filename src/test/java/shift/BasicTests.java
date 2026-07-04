package shift;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.github.tavi.shiftc.util.ShiftCalendar;


public class BasicTests {
    
    static final LocalDate start = LocalDate.of(2026, 7, 6);
    static final int workingDays = 5;
    static final int offDays = 2;

    static final long[] workingDaysArray = {
        start.toEpochDay(),
        start.plusWeeks(1).toEpochDay(),
        start.plusWeeks(2).plusDays(3).toEpochDay(),
    };
    static final long[] offDaysArray = {
        start.plusDays(5).toEpochDay(),
        start.plusDays(6).toEpochDay(),
        start.plusWeeks(1).plusDays(6).toEpochDay(),
    };


    static ShiftCalendar calendar = null;

    @BeforeAll
    public static void setup() {
        calendar = new ShiftCalendar(start.toEpochDay(), workingDays, offDays);
    }


    @Test
    public void setupTest() {
        final DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        assertEquals("2026-07-06", start.format(format));
    }

    @Test 
    public void dayDifferenceTest() {
        final int randomOffset = (int) (Math.random() * 100);

        final LocalDate dateA = LocalDate.of(2026, 7, 6);
        final LocalDate dateB = dateA.plusDays(randomOffset);

        assertEquals(
            randomOffset, 
            calendar.getDaysBetween(dateB.toEpochDay(), 
            dateA.toEpochDay()
        ));
    }

    @Test
    public void basicTest() {
        assertTrue(calendar.isWorkingDay(
            LocalDate.of(2026, 7, 13).toEpochDay()
        ));
        assertTrue(calendar.isDayOff(
            LocalDate.of(2026, 7, 11).toEpochDay()
        ));
    }

    @Test
    public void workingDaysTest() {
        for (final long epoch : workingDaysArray) {
            assertTrue(calendar.isWorkingDay(epoch));
        }
    }

    @Test
    public void offDaysTest() {
        for (final long epoch : offDaysArray) {
            assertTrue(calendar.isDayOff(epoch));
        }
    }

}
