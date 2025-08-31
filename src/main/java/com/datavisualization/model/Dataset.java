package com.datavisualization.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.List;
import java.util.stream.Collectors;

public class Dataset {
    private final StringProperty name;
    private final ObservableList<DataPoint> dataPoints;
    private final StringProperty xAxisLabel;
    private final StringProperty yAxisLabel;

    public Dataset(String name) {
        this.name = new SimpleStringProperty(name);
        this.dataPoints = FXCollections.observableArrayList();
        this.xAxisLabel = new SimpleStringProperty("X Axis");
        this.yAxisLabel = new SimpleStringProperty("Y Axis");
    }

    public Dataset(String name, List<DataPoint> dataPoints) {
        this.name = new SimpleStringProperty(name);
        this.dataPoints = FXCollections.observableArrayList(dataPoints);
        this.xAxisLabel = new SimpleStringProperty("X Axis");
        this.yAxisLabel = new SimpleStringProperty("Y Axis");
    }

    // Getters and setters
    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public ObservableList<DataPoint> getDataPoints() {
        return dataPoints;
    }

    public void addDataPoint(DataPoint dataPoint) {
        dataPoints.add(dataPoint);
    }

    public void removeDataPoint(DataPoint dataPoint) {
        dataPoints.remove(dataPoint);
    }

    public void clearData() {
        dataPoints.clear();
    }

    public String getXAxisLabel() {
        return xAxisLabel.get();
    }

    public void setXAxisLabel(String xAxisLabel) {
        this.xAxisLabel.set(xAxisLabel);
    }

    public StringProperty xAxisLabelProperty() {
        return xAxisLabel;
    }

    public String getYAxisLabel() {
        return yAxisLabel.get();
    }

    public void setYAxisLabel(String yAxisLabel) {
        this.yAxisLabel.set(yAxisLabel);
    }

    public StringProperty yAxisLabelProperty() {
        return yAxisLabel;
    }

    // Data validation methods
    public boolean isValid() {
        return dataPoints.size() > 0 && 
               dataPoints.stream().allMatch(dp -> 
                   dp.getLabel() != null && !dp.getLabel().trim().isEmpty() &&
                   !Double.isNaN(dp.getValue()) && !Double.isInfinite(dp.getValue())
               );
    }

    public double getTotalValue() {
        return dataPoints.stream()
                .mapToDouble(DataPoint::getValue)
                .sum();
    }

    public double getMaxValue() {
        return dataPoints.stream()
                .mapToDouble(DataPoint::getValue)
                .max()
                .orElse(0.0);
    }

    public double getMinValue() {
        return dataPoints.stream()
                .mapToDouble(DataPoint::getValue)
                .min()
                .orElse(0.0);
    }

    public List<String> getCategories() {
        return dataPoints.stream()
                .map(DataPoint::getCategory)
                .filter(cat -> cat != null && !cat.trim().isEmpty())
                .distinct()
                .collect(Collectors.toList());
    }

    public boolean hasCategories() {
        return dataPoints.stream()
                .anyMatch(dp -> dp.getCategory() != null && !dp.getCategory().trim().isEmpty());
    }

    @Override
    public String toString() {
        return "Dataset{" +
                "name='" + getName() + '\'' +
                ", dataPoints=" + dataPoints.size() +
                '}';
    }
}
