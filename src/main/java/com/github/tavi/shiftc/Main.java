package com.github.tavi.shiftc;

import java.util.Scanner;

import com.github.tavi.shiftc.ui.ShiftCalendarCLI;
import com.github.tavi.shiftc.ui.ShiftCalendarFX;

import javafx.application.Application;
import javafx.stage.Stage;


/**
 * The Shift Calculator can be used to check if some day is a working day
 * or a day off, based on the working week specifics.
 */
public class Main extends Application {
    
    /**
     * Launches the GUI application window.
     * DO NOT call this method manually; use {@code mvn javafx:run} instead.
     */
    public static void main(final String[] args) {
        launch(args);
    }

    
    ShiftCalendarFX calendar = null;

    @Override
    public void start(final Stage primaryStage) {
        calendar = new ShiftCalendarFX(primaryStage);
    }

    /** @apiNote Saves the user preferences to a file. */
    @Override
    public void stop() {
        calendar.save();
    }

    static void runCLI() {
        final Scanner scanner = new Scanner(System.in);
        final ShiftCalendarCLI app = new ShiftCalendarCLI(scanner);
        app.run();
        scanner.close();
    }
    
}