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

    static final int WIDTH = 320;
    static final int HEIGHT = 240;


    ShiftCalendarBase calendar = null;
    File configFile = null;
    ShiftCalendarSerializer serializer = new ShiftCalendarSerializer();

    TextField workingDaysField;
    TextField offDaysField;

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
    public ShiftCalendarFX(final Stage stage) {
        configFile = new File(pathname);
        calendar = configFile.exists() ? serializer.read(configFile) : new ShiftCalendarBase();

        final UiFactoryFx.DateChangeListener calendarUpdater = date -> calendar.setStartEpochDay(date.toEpochDay());
        startDate = new DatePicker(LocalDate.ofEpochDay(calendar.getStartEpochDay()));
        startDate.valueProperty().addListener(calendarUpdater);

        testDate = new DatePicker(LocalDate.now());
        response = new UiFactoryFx.ResponseField()
            .withPositiveResponse("It is a working day.")
            .withNegativeResponse("It is a day off.")
            .withWidth(WIDTH / 2)
            .withResponseSupplier(date -> calendar.test(date.toEpochDay()))
            .bind(testDate);
        
        final HBox topPanel = UiFactoryFx.createHPanel(
            UiFactoryFx.createLabel("Working days", WIDTH / 3), 
            UiFactoryFx.createLabel("Days-off", WIDTH / 3)
        );
        
        final UiFactoryFx.NumberChangeListener workingDaysUpdater = num -> calendar.setWorkingDays(num);
        workingDaysField = UiFactoryFx.createInputField(
            calendar.getWorkingDays(), WIDTH / 3
        );
        workingDaysField.textProperty().addListener(workingDaysUpdater);

        final UiFactoryFx.NumberChangeListener offDaysUpdater = num -> calendar.setOffDays(num);
        offDaysField = UiFactoryFx.createInputField(
            calendar.getOffDays(), WIDTH / 3
        );
        offDaysField.textProperty().addListener(offDaysUpdater);

        final HBox hPanel = UiFactoryFx.createHPanel(workingDaysField, offDaysField);
        final VBox root = UiFactoryFx.createVPanel(topPanel, hPanel, startDate, testDate, response);

        stage.setScene(new Scene(root, WIDTH, HEIGHT));
        stage.setTitle("Shift calculator");
        stage.show();
        testDate.requestFocus();
    }

    /** Saves the preferences to a file. */
    public void save() {
        serializer.write(calendar, configFile);
    }

}
