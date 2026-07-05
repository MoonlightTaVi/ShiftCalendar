package com.github.tavi.shiftc.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.List;

import com.github.tavi.shiftc.core.ShiftCalendarBase;
import com.github.tavi.shiftc.exceptions.SerializationException;


/**
 * A simple serializer that may be used to save the user's application
 * preferences to a file for re-usage.
 * Writes plain text to a TXT file on separate lines.
 */
public class ShiftCalendarSerializer {

    /** Saves the source class to a file. */
    public void write(final ShiftCalendarBase source, final File file) throws SerializationException {
        final String[] lines = {
            LocalDate.ofEpochDay(source.getStartEpochDay()).toString(),
            String.valueOf(source.getWorkingDays()),
            String.valueOf(source.getOffDays())
        };

        try {
            file.getParentFile().mkdirs();
            Files.write(
                file.toPath(), 
                List.of(lines), 
                StandardOpenOption.CREATE, 
                StandardOpenOption.TRUNCATE_EXISTING
            );
        }
        catch (final IOException e) {
            throw new SerializationException(e);
        }
    }

    /** Loads the target configuration from the file and returns it. */
    public ShiftCalendarBase read(final File file) throws SerializationException {
        final ShiftCalendarBase target = new ShiftCalendarBase();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            target.setStartDate(reader.readLine());
            target.setWorkingDays(Integer.parseInt(reader.readLine()));
            target.setOffDays(Integer.parseInt(reader.readLine()));
        }
        catch (final IOException | NumberFormatException e) {
            throw new SerializationException(e);
        }

        return target;
    }

}
