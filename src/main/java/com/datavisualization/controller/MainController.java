package com.datavisualization.controller;

import com.datavisualization.model.Dataset;
import com.datavisualization.model.DataPoint;
import com.datavisualization.service.ChartFactory;
import com.datavisualization.service.DataImportService;
import com.datavisualization.service.ExportService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.application.Platform;
import org.jfree.chart.JFreeChart;
import javafx.embed.swing.SwingNode;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import org.jfree.chart.ChartPanel;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML private BorderPane mainPane;
    @FXML private TableView<DataPoint> dataTable;
    @FXML private TableColumn<DataPoint, String> labelColumn;
    @FXML private TableColumn<DataPoint, Number> valueColumn;
    @FXML private TableColumn<DataPoint, String> categoryColumn;
    @FXML private ComboBox<ChartFactory.ChartType> chartTypeComboBox;
    @FXML private TextField titleTextField;
    @FXML private TextField xAxisTextField;
    @FXML private TextField yAxisTextField;
    @FXML private VBox chartContainer;
    @FXML private Button addRowButton;
    @FXML private Button removeRowButton;
    @FXML private Button clearDataButton;
    @FXML private Button loadSampleButton;
    @FXML private Button exportButton;
    @FXML private Label statusLabel;

    private Dataset currentDataset;
    private SwingNode chartNode;
    private ChartPanel chartPanel;
    private ObservableList<DataPoint> dataPoints;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupUI();
        setupDataTable();
        setupChartTypeComboBox();
        setupEventHandlers();
        loadSampleData();
    }

    private void setupUI() {
        // Initialize dataset
        currentDataset = new Dataset("New Dataset");
        dataPoints = FXCollections.observableArrayList();
        currentDataset.getDataPoints().addAll(dataPoints);

        // Setup status label
        statusLabel.setText("Ready");
    }

    private void setupDataTable() {
        // Setup table columns
        labelColumn.setCellValueFactory(data -> data.getValue().labelProperty());
        valueColumn.setCellValueFactory(data -> data.getValue().valueProperty());
        categoryColumn.setCellValueFactory(data -> data.getValue().categoryProperty());

        // Make table editable
        labelColumn.setCellFactory(col -> new TableCell<DataPoint, String>() {
            private final TextField textField = new TextField();
            {
                textField.setOnAction(e -> {
                    DataPoint dataPoint = getTableView().getItems().get(getIndex());
                    dataPoint.setLabel(textField.getText());
                    updateChart();
                });
                textField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
                    if (!isNowFocused) {
                        DataPoint dataPoint = getTableView().getItems().get(getIndex());
                        dataPoint.setLabel(textField.getText());
                        updateChart();
                    }
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    textField.setText(item);
                    setGraphic(textField);
                }
            }
        });

        valueColumn.setCellFactory(col -> new TableCell<DataPoint, Number>() {
            private final TextField textField = new TextField();
            {
                textField.setOnAction(e -> {
                    try {
                        double value = Double.parseDouble(textField.getText());
                        DataPoint dataPoint = getTableView().getItems().get(getIndex());
                        dataPoint.setValue(value);
                        updateChart();
                    } catch (NumberFormatException ex) {
                        textField.setText("0");
                    }
                });
                textField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
                    if (!isNowFocused) {
                        try {
                            double value = Double.parseDouble(textField.getText());
                            DataPoint dataPoint = getTableView().getItems().get(getIndex());
                            dataPoint.setValue(value);
                            updateChart();
                        } catch (NumberFormatException ex) {
                            textField.setText("0");
                        }
                    }
                });
            }

            @Override
            protected void updateItem(Number item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    textField.setText(item.toString());
                    setGraphic(textField);
                }
            }
        });

        categoryColumn.setCellFactory(col -> new TableCell<DataPoint, String>() {
            private final TextField textField = new TextField();
            {
                textField.setOnAction(e -> {
                    DataPoint dataPoint = getTableView().getItems().get(getIndex());
                    dataPoint.setCategory(textField.getText());
                    updateChart();
                });
                textField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
                    if (!isNowFocused) {
                        DataPoint dataPoint = getTableView().getItems().get(getIndex());
                        dataPoint.setCategory(textField.getText());
                        updateChart();
                    }
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    textField.setText(item);
                    setGraphic(textField);
                }
            }
        });

        dataTable.setItems(dataPoints);
    }

    private void setupChartTypeComboBox() {
        chartTypeComboBox.setItems(FXCollections.observableArrayList(
            ChartFactory.ChartType.PIE_CHART,
            ChartFactory.ChartType.BAR_CHART,
            ChartFactory.ChartType.LINE_CHART,
            ChartFactory.ChartType.HISTOGRAM
        ));
        chartTypeComboBox.setValue(ChartFactory.ChartType.PIE_CHART);
        chartTypeComboBox.setOnAction(e -> updateChart());
    }

    private void setupEventHandlers() {
        // Bind text fields to dataset properties
        titleTextField.textProperty().addListener((obs, oldVal, newVal) -> {
            currentDataset.setName(newVal);
            updateChart();
        });

        xAxisTextField.textProperty().addListener((obs, oldVal, newVal) -> {
            currentDataset.setXAxisLabel(newVal);
            updateChart();
        });

        yAxisTextField.textProperty().addListener((obs, oldVal, newVal) -> {
            currentDataset.setYAxisLabel(newVal);
            updateChart();
        });

        // Setup buttons
        addRowButton.setOnAction(e -> addNewRow());
        removeRowButton.setOnAction(e -> removeSelectedRow());
        clearDataButton.setOnAction(e -> clearData());
        loadSampleButton.setOnAction(e -> loadSampleData());
        exportButton.setOnAction(e -> exportChart());
    }

    private void addNewRow() {
        DataPoint newPoint = new DataPoint("New Item", 0.0, "");
        dataPoints.add(newPoint);
        updateChart();
        statusLabel.setText("Added new row");
    }

    private void removeSelectedRow() {
        DataPoint selected = dataTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dataPoints.remove(selected);
            updateChart();
            statusLabel.setText("Removed selected row");
        } else {
            showAlert("No Selection", "Please select a row to remove.");
        }
    }

    @FXML
    private void clearData() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Clear Data");
        alert.setHeaderText("Are you sure you want to clear all data?");
        alert.setContentText("This action cannot be undone.");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            dataPoints.clear();
            updateChart();
            statusLabel.setText("Data cleared");
        }
    }

    @FXML
    private void loadSampleData() {
        currentDataset = DataImportService.createSampleDataset();
        dataPoints.clear();
        dataPoints.addAll(currentDataset.getDataPoints());
        
        titleTextField.setText(currentDataset.getName());
        xAxisTextField.setText(currentDataset.getXAxisLabel());
        yAxisTextField.setText(currentDataset.getYAxisLabel());
        
        updateChart();
        statusLabel.setText("Sample data loaded");
    }

    @FXML
    private void importCSV() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Import CSV File");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("CSV Files", "*.csv")
        );

        File file = fileChooser.showOpenDialog(getStage());
        if (file != null) {
            try {
                currentDataset = DataImportService.importFromCSV(file);
                dataPoints.clear();
                dataPoints.addAll(currentDataset.getDataPoints());
                
                titleTextField.setText(currentDataset.getName());
                xAxisTextField.setText(currentDataset.getXAxisLabel());
                yAxisTextField.setText(currentDataset.getYAxisLabel());
                
                updateChart();
                statusLabel.setText("CSV file imported successfully");
            } catch (Exception e) {
                showAlert("Import Error", "Failed to import CSV file: " + e.getMessage());
                statusLabel.setText("Import failed");
            }
        }
    }

    @FXML
    private void importExcel() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Import Excel File");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Excel Files", "*.xlsx", "*.xls")
        );

        File file = fileChooser.showOpenDialog(getStage());
        if (file != null) {
            try {
                currentDataset = DataImportService.importFromExcel(file);
                dataPoints.clear();
                dataPoints.addAll(currentDataset.getDataPoints());
                
                titleTextField.setText(currentDataset.getName());
                xAxisTextField.setText(currentDataset.getXAxisLabel());
                yAxisTextField.setText(currentDataset.getYAxisLabel());
                
                updateChart();
                statusLabel.setText("Excel file imported successfully");
            } catch (Exception e) {
                showAlert("Import Error", "Failed to import Excel file: " + e.getMessage());
                statusLabel.setText("Import failed");
            }
        }
    }

    private void updateChart() {
        if (dataPoints.isEmpty()) {
            chartContainer.getChildren().clear();
            return;
        }

        try {
            ChartFactory.ChartType chartType = chartTypeComboBox.getValue();
            String title = titleTextField.getText().isEmpty() ? "Chart" : titleTextField.getText();
            
            JFreeChart chart = ChartFactory.createChart(currentDataset, chartType, title);
            
            if (chartPanel == null) {
                chartPanel = new ChartPanel(chart);
                chartPanel.setPreferredSize(new java.awt.Dimension(600, 400));
                chartNode = new SwingNode();
                chartNode.setContent(chartPanel);
            } else {
                chartPanel.setChart(chart);
            }
            
            chartContainer.getChildren().clear();
            chartContainer.getChildren().add(chartNode);
            
            statusLabel.setText("Chart updated");
        } catch (Exception e) {
            showAlert("Chart Error", "Failed to create chart: " + e.getMessage());
            statusLabel.setText("Chart creation failed");
        }
    }

    @FXML
    private void exportChart() {
        if (chartPanel == null || chartPanel.getChart() == null) {
            showAlert("Export Error", "No chart to export. Please create a chart first.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Export Chart");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("PNG Image", "*.png"),
            new FileChooser.ExtensionFilter("JPEG Image", "*.jpg"),
            new FileChooser.ExtensionFilter("PDF Document", "*.pdf"),
            new FileChooser.ExtensionFilter("SVG Vector", "*.svg")
        );

        File file = fileChooser.showSaveDialog(getStage());
        if (file != null) {
            try {
                String extension = getFileExtension(file.getName());
                switch (extension.toLowerCase()) {
                    case "png":
                    case "jpg":
                    case "jpeg":
                        ExportService.exportChartAsImage(chartPanel.getChart(), file, 800, 600);
                        break;
                    case "pdf":
                        ExportService.exportChartAsPDF(chartPanel.getChart(), file, 800, 600);
                        break;
                    case "svg":
                        ExportService.exportChartAsSVG(chartPanel.getChart(), file, 800, 600);
                        break;
                }
                statusLabel.setText("Chart exported successfully");
            } catch (Exception e) {
                showAlert("Export Error", "Failed to export chart: " + e.getMessage());
                statusLabel.setText("Export failed");
            }
        }
    }

    @FXML
    private void exportData() {
        if (dataPoints.isEmpty()) {
            showAlert("Export Error", "No data to export.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Export Data");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("CSV File", "*.csv"),
            new FileChooser.ExtensionFilter("JSON File", "*.json")
        );

        File file = fileChooser.showSaveDialog(getStage());
        if (file != null) {
            try {
                String extension = getFileExtension(file.getName());
                switch (extension.toLowerCase()) {
                    case "csv":
                        ExportService.exportDataAsCSV(currentDataset, file);
                        break;
                    case "json":
                        ExportService.exportDataAsJSON(currentDataset, file);
                        break;
                }
                statusLabel.setText("Data exported successfully");
            } catch (Exception e) {
                showAlert("Export Error", "Failed to export data: " + e.getMessage());
                statusLabel.setText("Export failed");
            }
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private Stage getStage() {
        return (Stage) mainPane.getScene().getWindow();
    }

    @FXML
    private void exit() {
        Platform.exit();
    }

    @FXML
    private void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Data Visualization Tool");
        alert.setContentText("A Java application for creating interactive data visualizations.\n\n" +
                           "Features:\n" +
                           "• Multiple chart types (Pie, Bar, Line, Histogram)\n" +
                           "• Data import from CSV and Excel files\n" +
                           "• Real-time chart updates\n" +
                           "• Export functionality\n" +
                           "• Professional JavaFX interface\n\n" +
                           "Version 1.0.0");
        alert.showAndWait();
    }

    private String getFileExtension(String filename) {
        int lastDot = filename.lastIndexOf('.');
        return lastDot > 0 ? filename.substring(lastDot + 1) : "";
    }
}
