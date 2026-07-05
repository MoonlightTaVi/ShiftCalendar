package com.github.tavi.shiftc;

import java.io.File;
import java.util.Scanner;

import com.github.tavi.shiftc.ui.ShiftCalendarApplication;
import com.github.tavi.shiftc.ui.ShiftCalendarCLI;


/**
 * The Shift Calculator can be used to check if some day is a working day
 * or a day off, based on the working week specifics.
 */
public class Main {
    
    public static void main(final String[] args) {
        final Scanner scanner = new Scanner(System.in);
        final File config = new File("./user-preferences.txt");

        final ShiftCalendarApplication app = 
            config.exists() 
            ? new ShiftCalendarCLI(scanner, config) 
            : new ShiftCalendarCLI(scanner);
        
        app.run();
        scanner.close();
    }
    
}