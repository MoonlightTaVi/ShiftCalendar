package com.github.tavi.shiftc;

import java.io.File;
import java.time.LocalDate;
import java.util.Scanner;

import com.github.tavi.shiftc.core.ShiftCalendarBase;
import com.github.tavi.shiftc.util.ShiftCalendarSerializer;


/**
 * The Shift Calculator can be used to check if some day is a working day
 * or a day off, based on the working week specifics.
 */
public class Main {

    static final Scanner scanner = new Scanner(System.in);
    static final ShiftCalendarSerializer serializer = new ShiftCalendarSerializer();
    
    public static void main(final String[] args) {
        final File config = new File("./user-preferences.txt");
        final ShiftCalendarBase calendar = config.exists() ? serializer.read(config) : createNew();
        runCLI(calendar);
        scanner.close();
        serializer.write(calendar, config);
    }


    /** Runs the application from the command line, using the STD console. */
    private static void runCLI(final ShiftCalendarBase calendar) {
        System.out.println("Enter any date in the default format to test it.");
        System.out.println("To quit, simply press enter.");
        System.out.println("Example: %s".formatted(LocalDate.now()));
        String input = null;
        while (true) {
            System.out.print(">: ");
            input = scanner.nextLine();
            if (input.isEmpty())
                break;
            if (calendar.test(input))
                System.out.println("It is a working day");
            else
                System.out.println("It is a day off");
        }

        scanner.close();
    }

    /** Prompts the user to create a new {@link ShiftCalendarBase} instance. */
    private static ShiftCalendarBase createNew() {
        System.out.println("Please, enter the initial configuration in a single line:");
        System.out.println("- Starting date (e.g. any Monday for a 5/2 week)");
        System.out.println("- Number of working days");
        System.out.println("- Number of off-work days");
        System.out.println("Example: 2011-12-31 5 2.");

        System.out.print(">: ");
        final ShiftCalendarBase calendar = new ShiftCalendarBase();
        calendar.setStartDate(scanner.next());
        calendar.setWorkingDays(scanner.nextInt());
        calendar.setOffDays(scanner.nextInt());
        scanner.nextLine();

        return calendar;
    }
}