package com.github.tavi.shiftc.ui;

import java.io.File;
import java.time.LocalDate;
import java.util.Scanner;

import com.github.tavi.shiftc.core.ShiftCalendarBase;
import com.github.tavi.shiftc.util.ShiftCalendarSerializer;


/** May be used to run the application interactive in the comand line. */
public class ShiftCalendarCLI implements ShiftCalendarApplication {

    final Scanner scanner;
    final File configFile;
    final ShiftCalendarSerializer serializer = new ShiftCalendarSerializer();

    ShiftCalendarBase calendar = null;

    /**
     * Creates a new default instance of the calendar.
     * 
     * @param scanner       The STDIN scanner to read the user input.
     */
    public ShiftCalendarCLI(final Scanner scanner) {
        this.scanner = scanner;
        configFile = new File("./user-preferences.txt");

        System.out.println("Please, enter the initial configuration in a single line:");
        System.out.println("- Starting date (e.g. any Monday for a 5/2 week)");
        System.out.println("- Number of working days");
        System.out.println("- Number of off-work days");
        System.out.println("Example: 2011-12-31 5 2");

        System.out.print(">: ");
        calendar = new ShiftCalendarBase();
        calendar.setStartDate(scanner.next());
        calendar.setWorkingDays(scanner.nextInt());
        calendar.setOffDays(scanner.nextInt());
        scanner.nextLine();
    }

    /**
     * Loads the application configuration from the file.
     * 
     * @param scanner       The STDIN scanner to read the user input.
     * @param configFile    The file that contains the user preferences.
     */
    public ShiftCalendarCLI(final Scanner scanner, final File configFile) {
        this.scanner = scanner;
        this.configFile = configFile;
        calendar = serializer.read(configFile);
    }


    @Override
    public void run() {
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

        serializer.write(calendar, configFile);
    }

}
