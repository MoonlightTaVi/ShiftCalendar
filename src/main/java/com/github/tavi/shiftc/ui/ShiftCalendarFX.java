package com.github.tavi.shiftc.ui;

import java.io.File;
import java.time.LocalDate;

import com.github.tavi.shiftc.core.ShiftCalendarBase;
import com.github.tavi.shiftc.util.ShiftCalendarSerializer;

import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * A GUI version of the shift calendar powered by JavaFX.
 */
public class ShiftCalendarFX {

    /** The path to the preferences file. */
    static final String pathname = "./user-preferences.txt";

    /** The width of the application window in pixels. */
    static final int WIDTH = 320;
    /** The height of the application window in pixels. */
    static final int HEIGHT = 240;


    ShiftCalendarBase calendar = null;
    File configFile = null;
    ShiftCalendarSerializer serializer = new ShiftCalendarSerializer();

    TextField workingDaysField;
    TextField offDaysField;

    /** @see ShiftCalendarBase#getStartEpochDay() */
    DatePicker startDate;
    /** The date to be tested. */
    DatePicker testedDate;
    /** The application response about the tested date. */
    TextField response;


    /** 
     * Initializes the JavaFX calendar application.
     * 
     * @param args          The launch arguments from the {@code main()} method.
     */
    public ShiftCalendarFX(final Stage stage) {
        // Set up the base calendar; load from the file if possible
        configFile = new File(pathname);
        calendar = configFile.exists() ? serializer.read(configFile) : new ShiftCalendarBase();

        // Set up the starting date
        final UiFactoryFx.DateChangeListener calendarUpdater = date -> calendar.setStartEpochDay(date.toEpochDay());
        startDate = new DatePicker(LocalDate.ofEpochDay(calendar.getStartEpochDay()));
        startDate.valueProperty().addListener(calendarUpdater);

        // Set up the tested date and bind it to the textual response
        testedDate = new DatePicker(LocalDate.now());
        response = new UiFactoryFx.ResponseField()
            .withPositiveResponse("It is a working day.")
            .withNegativeResponse("It is a day off.")
            .withWidth(WIDTH / 2)
            .withResponseSupplier(date -> calendar.test(date.toEpochDay()))
            .bind(testedDate);
        
        // Set up static tooltips
        final HBox tooltipsPanel = UiFactoryFx.createHPanel(
            UiFactoryFx.createLabel("Working days", WIDTH / 3), 
            UiFactoryFx.createLabel("Days-off", WIDTH / 3)
        );
        
        // The working days input field
        final UiFactoryFx.NumberChangeListener workingDaysUpdater = num -> calendar.setWorkingDays(num);
        workingDaysField = UiFactoryFx.createInputField(
            calendar.getWorkingDays(), WIDTH / 3
        );
        workingDaysField.textProperty().addListener(workingDaysUpdater);
        // The days-off input field
        final UiFactoryFx.NumberChangeListener offDaysUpdater = num -> calendar.setOffDays(num);
        offDaysField = UiFactoryFx.createInputField(
            calendar.getOffDays(), WIDTH / 3
        );
        offDaysField.textProperty().addListener(offDaysUpdater);
        // The panel for these input fields
        final HBox inputPanel = UiFactoryFx.createHPanel(
            workingDaysField, 
            offDaysField
        );

        // The vertical root panel
        final VBox root = UiFactoryFx.createVPanel(
            tooltipsPanel, 
            inputPanel, 
            startDate, 
            testedDate, 
            response
        );

        // Last step
        stage.setScene(new Scene(root, WIDTH, HEIGHT));
        stage.setTitle("Shift calculator");
        stage.show();
        testedDate.requestFocus();
    }

    
    /** Saves the preferences to a file. */
    public void save() {
        serializer.write(calendar, configFile);
    }

}
