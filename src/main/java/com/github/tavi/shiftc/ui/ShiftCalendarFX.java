package com.github.tavi.shiftc.ui;

import java.io.File;
import java.time.LocalDate;

import com.github.tavi.shiftc.core.ShiftCalendarBase;
import com.github.tavi.shiftc.util.ShiftCalendarSerializer;

import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * A GUI version of the shift calendar powered by JavaFX.
 */
public class ShiftCalendarFX implements ShiftCalendarApplication {

    /** The path to the preferences file. */
    static final String pathname = "./user-preferences.txt";


    ShiftCalendarBase calendar = null;
    File configFile = null;
    ShiftCalendarSerializer serializer = new ShiftCalendarSerializer();

    /** @see ShiftCalendarBase#getStartEpochDay() */
    DatePicker startDate;
    /** The date to be tested. */
    DatePicker testDate;
    /** The application response about the tested date. */
    TextField response;

    /** 
     * Initializes the JavaFX calendar application.
     * 
     * @param args          The launch arguments from the {@code main()} method.
     */
    public ShiftCalendarFX() {
        configFile = new File(pathname);
        calendar = configFile.exists() ? serializer.read(configFile) : new ShiftCalendarBase();
    }


    public void start(final Stage stage) {
        startDate = new DatePicker(LocalDate.ofEpochDay(calendar.getStartEpochDay()));
        testDate = new DatePicker(LocalDate.now());
        response = new TextField();
        final VBox root = new VBox(10, startDate, testDate, response);

        stage.setScene(new Scene(root, 300, 150));
        stage.setTitle("Shift calculator");
        stage.show();

        run();
    }

    /** @apiNote Configures the JavaFX application window and updates it. */
    @Override
    public void run() {
        startDate.valueProperty().addListener(
            (obs, oldDate, newDate) -> {
                calendar.setStartEpochDay(newDate.toEpochDay());
            });
        
        testDate.valueProperty().addListener(
            (obs, oldDate, newDate) -> {
                final boolean isWorkingDay = calendar.test(newDate.toEpochDay());
                response.setText(isWorkingDay ? "It is a working day." : "It is a day-off.");
            });
        
        // Force-update the response
        testDate.setValue(LocalDate.now());
    }

}
