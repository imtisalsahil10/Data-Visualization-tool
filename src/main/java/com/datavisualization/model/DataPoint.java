package com.datavisualization.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class DataPoint {
    private final StringProperty label;
    private final DoubleProperty value;
    private final StringProperty category;

    public DataPoint(String label, double value) {
        this.label = new SimpleStringProperty(label);
        this.value = new SimpleDoubleProperty(value);
        this.category = new SimpleStringProperty("");
    }

    public DataPoint(String label, double value, String category) {
        this.label = new SimpleStringProperty(label);
        this.value = new SimpleDoubleProperty(value);
        this.category = new SimpleStringProperty(category);
    }

    // Getters and setters
    public String getLabel() {
        return label.get();
    }

    public void setLabel(String label) {
        this.label.set(label);
    }

    public StringProperty labelProperty() {
        return label;
    }

    public double getValue() {
        return value.get();
    }

    public void setValue(double value) {
        this.value.set(value);
    }

    public DoubleProperty valueProperty() {
        return value;
    }

    public String getCategory() {
        return category.get();
    }

    public void setCategory(String category) {
        this.category.set(category);
    }

    public StringProperty categoryProperty() {
        return category;
    }

    @Override
    public String toString() {
        return "DataPoint{" +
                "label='" + getLabel() + '\'' +
                ", value=" + getValue() +
                ", category='" + getCategory() + '\'' +
                '}';
    }
}
