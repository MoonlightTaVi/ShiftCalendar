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

public class UiFactoryFx {

    public static TextField createLabel(final Object text, final int width) {
        final TextField tf = new TextField(text.toString());
        tf.setMaxWidth(width);
        tf.setEditable(false);
        tf.setBackground(Background.EMPTY);
        tf.setAlignment(Pos.CENTER);
        return tf;
    }

    public static TextField createInputField(final Object text, final int width) {
        final TextField tf = new TextField(text.toString());
        tf.setMaxWidth(width);
        tf.setAlignment(Pos.CENTER);
        return tf;
    }

    public static HBox createHPanel(final Node... nodes) {
        final HBox hbox = new HBox(10, nodes);
        hbox.setAlignment(Pos.CENTER);
        return hbox;
    }

    public static VBox createVPanel(final Node... nodes) {
        final VBox vbox = new VBox(10, nodes);
        vbox.setAlignment(Pos.CENTER);
        return vbox;
    }

    
    @FunctionalInterface
    static interface NumberChangeListener extends ChangeListener<String> {
    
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
    static interface DateChangeListener extends ChangeListener<LocalDate> {
    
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

    static class ResponseField implements DateChangeListener {
        
        int width = 150;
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

        ResponseField withWidth(final int width) {
            this.width = width;
            return this;
        }
    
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
    
        String getResponse(final LocalDate testedDate) {
            return mapper.apply(testedDate) ? positiveResponse : negativeResponse;
        }
    
        @Override
        public void update(final LocalDate newValue) {
            field.setText(getResponse(newValue));
        }
    
    }

}
