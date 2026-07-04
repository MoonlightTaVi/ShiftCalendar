package com.github.tavi.shiftc;

import java.time.LocalDate;
import java.util.Scanner;

import com.github.tavi.shiftc.util.ShiftCalendar;

public class Main {
    
    public static void main(final String[] args) {
        run();
    }

    private static void run() {
        final Scanner scanner = new Scanner(System.in);

        final String[] setup = scanner.nextLine().split(" ");
        final ShiftCalendar calendar = new ShiftCalendar(
                LocalDate.parse(setup[0]).toEpochDay(), 
                Integer.parseInt(setup[1]), 
                Integer.parseInt(setup[2])
            );

        String input = null;
        while (!(input = scanner.nextLine()).isEmpty()) {
            if (calendar.isWorkingDay(LocalDate.parse(input).toEpochDay()))
                System.out.print("It is a working day");
            else
                System.out.print("It is a day off");
        }

        scanner.close();
    }

}