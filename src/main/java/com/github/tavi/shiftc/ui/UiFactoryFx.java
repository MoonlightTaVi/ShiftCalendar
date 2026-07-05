package com.github.tavi.shiftc.ui;

import java.time.LocalDate;
import java.util.function.Function;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


/**
 * Static factory methods, interfaces and classes for JavaFX UI creation.
 */
public class UiFactoryFx {

    /** Creates a new immutable (static) label with the given properties. */
    public static TextField createLabel(final Object text, final int width) {
        final TextField tf = new TextField(text.toString());
        tf.setMaxWidth(width);
        tf.setEditable(false);
        tf.setBackground(Background.EMPTY);
        tf.setAlignment(Pos.CENTER);
        return tf;
    }

    /** Creates a input field with the given properties. */
    public static TextField createInputField(final Object text, final int width) {
        final TextField tf = new TextField(text.toString());
        tf.setMaxWidth(width);
        tf.setAlignment(Pos.CENTER);
        return tf;
    }

    /** Creates a new horizontal panel for the provided items. */
    public static HBox createHPanel(final Node... nodes) {
        final HBox hbox = new HBox(10, nodes);
        hbox.setAlignment(Pos.CENTER);
        return hbox;
    }

    /** Creates a new vertical panel for the provided items. */
    public static VBox createVPanel(final Node... nodes) {
        final VBox vbox = new VBox(10, nodes);
        vbox.setAlignment(Pos.CENTER);
        return vbox;
    }

    
    /**
     * This functional interface extends {@link ChangeListener} and is notified
     * when a text field value is updated;
     * it also safely parses this value to an {@code int} number.
     */
    @FunctionalInterface
    static interface NumberChangeListener extends ChangeListener<String> {
    
        /**
         * Invoked when the value of the text field is changed.
         * 
         * @param newValue      A new integer value of the field.
         */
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

    /**
     * A simple functional extension to the {@link ChangeListener}
     * that processes only the new {@link LocalDate} value.
     */
    @FunctionalInterface
    static interface DateChangeListener extends ChangeListener<LocalDate> {
    
        /**
         * Invoked when the {@code DatePicker} value is updated.
         * 
         * @param newValue      New date value.
         */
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

    /**
     * A simple builder to a {@link TextFiled} instance that maps the provided
     * date to a boolean and then updates the text value based on that boolean.
     */
    static class ResponseField implements DateChangeListener {
        
        int width = 150;
        TextField field;
        Function<LocalDate,Boolean> mapper;
        String positiveResponse;
        String negativeResponse;
    
        /**
         * This text will be displayed if the result is {@code true}.
         */
        ResponseField withPositiveResponse(final String text) {
            positiveResponse = text;
            return this;
        }
    
        /**
         * This text will be displayed if the result is {@code false}.
         */
        ResponseField withNegativeResponse(final String text) {
            negativeResponse = text;
            return this;
        }
    
        /**
         * This function maps the provided date to a boolean result.
         */
        ResponseField withResponseSupplier(final Function<LocalDate,Boolean> mapper) {
            this.mapper = mapper;
            return this;
        }

        /**
         * Sets the width of the label.
         */
        ResponseField withWidth(final int width) {
            this.width = width;
            return this;
        }
    
        /**
         * Binds the label to the {@link DatePicker}, 
         * initializes the {@link TextField} and returns it.
         * 
         * @param datePicker    The picker will provide the date for mapping.
         * @return              The created label.
         */
        TextField bind(final DatePicker datePicker) {
            field = new TextField();
            field.setEditable(false);
            field.setMaxWidth(width);
            field.setBackground(Background.EMPTY);
            field.setAlignment(Pos.CENTER);
            datePicker.valueProperty().addListener(this);
            field.setText(getResponse(datePicker.getValue()));
            return field;
        }
    
        /**
         * Maps the date to a string response, based on the boolean result.
         */
        String getResponse(final LocalDate testedDate) {
            return mapper.apply(testedDate) ? positiveResponse : negativeResponse;
        }
    
        @Override
        public void update(final LocalDate newValue) {
            field.setText(getResponse(newValue));
        }
    
    }

}
