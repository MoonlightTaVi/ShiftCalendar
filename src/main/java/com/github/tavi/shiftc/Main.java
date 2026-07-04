package com.github.tavi.shiftc;

import java.util.Scanner;


/**
 * The Shift Calculator can be used to check if some day is a working day
 * or a day off, based on the working week specifics.
 */
public class Main {
    
    public static void main(final String[] args) {
        run();
    }


    /** Runs the application from the command line, using the STD console. */
    private static void run() {
        System.out.println("Please, enter the initial configuration in a single line:");
        System.out.println("- Starting date (e.g. any Monday for a 5/2 week)");
        System.out.println("- Number of working days");
        System.out.println("- Number of off-work days");
        System.out.println("Example: 2011-12-31 5 2.");
        System.out.println("To quit, simply press enter.");

        final Scanner scanner = new Scanner(System.in);
        System.out.print(">: ");
        
        final ShiftCalendarBase calendar = new ShiftCalendarBase();
        calendar.setStartDate(scanner.next());
        calendar.setWorkingDays(scanner.nextInt());
        calendar.setOffDays(scanner.nextInt());
        scanner.nextLine();
        
        System.out.println("Enter any date in the same format to test it...");
        String input = null;
        while (!(input = scanner.nextLine()).isEmpty()) {
            if (calendar.test(input))
                System.out.println("It is a working day");
            else
                System.out.println("It is a day off");
        }

        scanner.close();
    }

}