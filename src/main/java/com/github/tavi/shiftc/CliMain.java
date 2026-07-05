package com.github.tavi.shiftc;

import java.util.Scanner;

import com.github.tavi.shiftc.ui.ShiftCalendarCLI;

/**
 * A simple command-line interface version of the application.
 */
public class CliMain {

    public static void main(final String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final ShiftCalendarCLI app = new ShiftCalendarCLI(scanner);
        app.run();
        scanner.close();
    }

}
