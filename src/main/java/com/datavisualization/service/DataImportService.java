package com.datavisualization.service;

import com.datavisualization.model.Dataset;
import com.datavisualization.model.DataPoint;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataImportService {

    public static Dataset importFromCSV(File file) throws IOException, CsvException {
        Dataset dataset = new Dataset("Imported from CSV");
        
        try (CSVReader reader = new CSVReader(new FileReader(file))) {
            List<String[]> rows = reader.readAll();
            
            if (rows.isEmpty()) {
                throw new IOException("CSV file is empty");
            }
            
            // Assume first row contains headers
            String[] headers = rows.get(0);
            boolean hasCategories = headers.length > 2;
            
            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);
                if (row.length >= 2) {
                    try {
                        String label = row[0].trim();
                        double value = Double.parseDouble(row[1].trim());
                        String category = hasCategories && row.length > 2 ? row[2].trim() : "";
                        
                        DataPoint dataPoint = new DataPoint(label, value, category);
                        dataset.addDataPoint(dataPoint);
                    } catch (NumberFormatException e) {
                        System.err.println("Skipping invalid row " + (i + 1) + ": " + String.join(",", row));
                    }
                }
            }
        }
        
        return dataset;
    }

    public static Dataset importFromExcel(File file) throws IOException {
        Dataset dataset = new Dataset("Imported from Excel");
        
        try (Workbook workbook = new XSSFWorkbook(new FileInputStream(file))) {
            Sheet sheet = workbook.getSheetAt(0);
            
            boolean hasCategories = false;
            int categoryColumn = -1;
            
            // Check if there are categories (more than 2 columns)
            Row headerRow = sheet.getRow(0);
            if (headerRow != null && headerRow.getLastCellNum() > 2) {
                hasCategories = true;
                categoryColumn = 2;
            }
            
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell labelCell = row.getCell(0);
                    Cell valueCell = row.getCell(1);
                    
                    if (labelCell != null && valueCell != null) {
                        try {
                            String label = getCellValueAsString(labelCell);
                            double value = getCellValueAsDouble(valueCell);
                            String category = "";
                            
                            if (hasCategories && categoryColumn >= 0) {
                                Cell categoryCell = row.getCell(categoryColumn);
                                if (categoryCell != null) {
                                    category = getCellValueAsString(categoryCell);
                                }
                            }
                            
                            if (!label.trim().isEmpty()) {
                                DataPoint dataPoint = new DataPoint(label.trim(), value, category.trim());
                                dataset.addDataPoint(dataPoint);
                            }
                        } catch (NumberFormatException e) {
                            System.err.println("Skipping invalid row " + (i + 1));
                        }
                    }
                }
            }
        }
        
        return dataset;
    }

    public static Dataset importFromDatabase(String url, String username, String password, String query) 
            throws SQLException {
        Dataset dataset = new Dataset("Imported from Database");
        
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (resultSet.next()) {
                if (columnCount >= 2) {
                    String label = resultSet.getString(1);
                    double value = resultSet.getDouble(2);
                    String category = columnCount > 2 ? resultSet.getString(3) : "";
                    
                    if (label != null && !label.trim().isEmpty()) {
                        DataPoint dataPoint = new DataPoint(label.trim(), value, category != null ? category.trim() : "");
                        dataset.addDataPoint(dataPoint);
                    }
                }
            }
        }
        
        return dataset;
    }

    public static Dataset createSampleDataset() {
        Dataset dataset = new Dataset("Sample Data");
        
        dataset.addDataPoint(new DataPoint("Product A", 150, "Category 1"));
        dataset.addDataPoint(new DataPoint("Product B", 200, "Category 1"));
        dataset.addDataPoint(new DataPoint("Product C", 120, "Category 2"));
        dataset.addDataPoint(new DataPoint("Product D", 180, "Category 2"));
        dataset.addDataPoint(new DataPoint("Product E", 90, "Category 3"));
        dataset.addDataPoint(new DataPoint("Product F", 250, "Category 3"));
        
        dataset.setXAxisLabel("Products");
        dataset.setYAxisLabel("Sales");
        
        return dataset;
    }

    private static String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }

    private static double getCellValueAsDouble(Cell cell) {
        switch (cell.getCellType()) {
            case NUMERIC:
                return cell.getNumericCellValue();
            case STRING:
                return Double.parseDouble(cell.getStringCellValue());
            case FORMULA:
                return cell.getNumericCellValue();
            default:
                throw new NumberFormatException("Cannot convert cell to double");
        }
    }
}
