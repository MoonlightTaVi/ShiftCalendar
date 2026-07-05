package com.github.tavi.shiftc;

import java.util.Scanner;

import com.github.tavi.shiftc.ui.ShiftCalendarApplication;
import com.github.tavi.shiftc.ui.ShiftCalendarCLI;
import com.github.tavi.shiftc.ui.ShiftCalendarFX;

import javafx.application.Application;
import javafx.stage.Stage;


/**
 * The Shift Calculator can be used to check if some day is a working day
 * or a day off, based on the working week specifics.
 */
public class Main extends Application {
    
    public static void main(final String[] args) {
        launch(args);
    }

    @Override
    public void start(final Stage primaryStage) {
        final ShiftCalendarFX app = new ShiftCalendarFX();
        app.start(primaryStage);
    }

    static void runCLI() {
        final Scanner scanner = new Scanner(System.in);
        final ShiftCalendarApplication app = new ShiftCalendarCLI(scanner);
        app.run();
        scanner.close();
    }
    
}