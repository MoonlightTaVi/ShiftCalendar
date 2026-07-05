package shift;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.github.tavi.shiftc.core.ShiftCalendarBase;
import com.github.tavi.shiftc.util.ShiftCalendarSerializer;


/** Saving user preferences to a file. */
public class SerializationTests {

    static File file = null;

    @BeforeAll
    public static void setup() {
        file = new File("./serialization-test.txt");
    }

    @AfterAll
    public static void tearDown() {
        file.delete();
    }


    @Test
    public void serializationSuccess() {
        final ShiftCalendarSerializer serializer = new ShiftCalendarSerializer();
        final ShiftCalendarBase source = new ShiftCalendarBase(0, 5, 2);
        serializer.write(source, file);
        final ShiftCalendarBase target = serializer.read(file);
        assertEquals(source, target);
    }

}
