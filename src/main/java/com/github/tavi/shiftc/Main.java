package com.github.tavi.shiftc;

import java.util.Scanner;


public class Main {
    
    public static void main(final String[] args) {
        run();
    }

    private static void run() {
        final Scanner scanner = new Scanner(System.in);
        
        final ShiftCalendarBase calendar = new ShiftCalendarBase();
        calendar.setStartDate(scanner.next());
        calendar.setWorkingDays(scanner.nextInt());
        calendar.setOffDays(scanner.nextInt());
        scanner.nextLine();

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