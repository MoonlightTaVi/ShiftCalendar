package com.github.tavi.shiftc;

import com.github.tavi.shiftc.ui.ShiftCalendarFX;

import javafx.application.Application;
import javafx.stage.Stage;


/**
 * The JavaFX GUI version of the application. 
 * Can be launched via {@code mvn javafx:run}.
 */
public class GuiMainFx extends Application {
    
    /**
     * Launches the GUI application window.
     * DO NOT call this method manually.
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
    
}