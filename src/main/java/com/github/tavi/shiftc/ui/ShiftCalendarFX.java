package com.github.tavi.shiftc.ui;

import java.io.File;
import java.time.LocalDate;
import java.util.function.Function;

import com.github.tavi.shiftc.core.ShiftCalendarBase;
import com.github.tavi.shiftc.util.ShiftCalendarSerializer;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * A GUI version of the shift calendar powered by JavaFX.
 */
public class ShiftCalendarFX {

    /** The path to the preferences file. */
    static final String pathname = "./user-preferences.txt";

    static TextField createLabel(final String text) {
        final TextField tf = new TextField(text);
        tf.setBackground(Background.EMPTY);
        tf.setEditable(false);
        tf.setMaxWidth(125);
        tf.setAlignment(Pos.CENTER);
        return tf;
    }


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

        final DateChangeListener calendarUpdater = date -> calendar.setStartEpochDay(date.toEpochDay());
        startDate = new DatePicker(LocalDate.ofEpochDay(calendar.getStartEpochDay()));
        startDate.valueProperty().addListener(calendarUpdater);

        testDate = new DatePicker(LocalDate.now());
        response = new ResponseField()
            .withPositiveResponse("It is a working day.")
            .withNegativeResponse("It is a day off.")
            .withResponseSupplier(date -> calendar.test(date.toEpochDay()))
            .bind(testDate);
        
        final HBox topPanel = new HBox(10, createLabel("Working days"), createLabel("Days-off"));
        topPanel.setAlignment(Pos.CENTER);
        
        final NumberChangeListener workingDaysUpdater = num -> calendar.setWorkingDays(num);
        workingDaysField = new TextField(String.valueOf(calendar.getWorkingDays()));
        workingDaysField.setMaxWidth(125);
        workingDaysField.textProperty().addListener(workingDaysUpdater);

        final NumberChangeListener offDaysUpdater = num -> calendar.setOffDays(num);
        offDaysField = new TextField(String.valueOf(calendar.getOffDays()));
        offDaysField.setMaxWidth(125);
        offDaysField.textProperty().addListener(offDaysUpdater);

        final HBox hPanel = new HBox(10, workingDaysField, offDaysField);
        hPanel.setAlignment(Pos.CENTER);

        final VBox root = new VBox(10, topPanel, hPanel, startDate, testDate, response);
        root.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(root, 320, 200));
        stage.setTitle("Shift calculator");
        stage.show();
        testDate.requestFocus();
    }

    /** Saves the preferences to a file. */
    public void save() {
        serializer.write(calendar, configFile);
    }


    interface NumberChangeListener extends ChangeListener<String> {

        void update(int newValue);

        @Override
        default void changed(
                final ObservableValue<? extends String> observable, 
                final String oldValue, 
                final String newValue
            ) 
        {
            try {
                final int value = Integer.parseInt(newValue);
                if (value > 0)
                    update(value);
            } 
            catch (final NumberFormatException e) { }
        }

    }

    @FunctionalInterface
    interface DateChangeListener extends ChangeListener<LocalDate> {

        void update(LocalDate newValue);

        @Override
        default void changed(
                final ObservableValue<? extends LocalDate> observable, 
                final LocalDate oldValue, 
                final LocalDate newValue
            ) 
        {
            update(newValue);
        }
    }
    
    class ResponseField implements DateChangeListener {

        TextField field;
        Function<LocalDate,Boolean> mapper;
        String positiveResponse;
        String negativeResponse;

        ResponseField withPositiveResponse(final String text) {
            positiveResponse = text;
            return this;
        }

        ResponseField withNegativeResponse(final String text) {
            negativeResponse = text;
            return this;
        }

        ResponseField withResponseSupplier(final Function<LocalDate,Boolean> mapper) {
            this.mapper = mapper;
            return this;
        }

        TextField bind(final DatePicker datePicker) {
            field = new TextField();
            field.setEditable(false);
            field.setMaxWidth(150);
            field.setBackground(Background.EMPTY);
            field.setAlignment(Pos.CENTER);
            datePicker.valueProperty().addListener(this);
            field.setText(getResponse(datePicker.getValue()));
            return field;
        }

        String getResponse(final LocalDate testedDate) {
            return mapper.apply(testedDate) ? positiveResponse : negativeResponse;
        }

        @Override
        public void update(final LocalDate newValue) {
            field.setText(getResponse(newValue));
        }

    }
}
