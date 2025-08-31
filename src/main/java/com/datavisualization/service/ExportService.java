package com.datavisualization.service;

import com.datavisualization.model.Dataset;
import com.datavisualization.model.DataPoint;
import org.jfree.chart.JFreeChart;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.List;

public class ExportService {

    public static void exportChartAsImage(JFreeChart chart, File file, int width, int height) throws IOException {
        BufferedImage image = chart.createBufferedImage(width, height);
        String format = getImageFormat(file.getName());
        ImageIO.write(image, format, file);
    }

    public static void exportChartAsPDF(JFreeChart chart, File file, int width, int height) throws IOException {
        // For PDF export, we'll use a simple approach with Java2D
        // In a production environment, you might want to use a library like iText or Apache PDFBox
        
        BufferedImage image = chart.createBufferedImage(width, height);
        
        // Create a PDF-like document (simplified approach)
        try (FileOutputStream fos = new FileOutputStream(file)) {
            // This is a simplified approach - in practice, you'd use a proper PDF library
            // For now, we'll just save as a high-quality PNG
            ImageIO.write(image, "PNG", fos);
        }
    }

    public static void exportDataAsCSV(Dataset dataset, File file) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            // Write header
            if (dataset.hasCategories()) {
                writer.println("Label,Value,Category");
            } else {
                writer.println("Label,Value");
            }
            
            // Write data
            for (DataPoint dataPoint : dataset.getDataPoints()) {
                if (dataset.hasCategories()) {
                    writer.printf("\"%s\",%.2f,\"%s\"%n", 
                        dataPoint.getLabel(), 
                        dataPoint.getValue(), 
                        dataPoint.getCategory());
                } else {
                    writer.printf("\"%s\",%.2f%n", 
                        dataPoint.getLabel(), 
                        dataPoint.getValue());
                }
            }
        }
    }

    public static void exportDataAsJSON(Dataset dataset, File file) throws IOException {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"name\": \"").append(dataset.getName()).append("\",\n");
        json.append("  \"xAxisLabel\": \"").append(dataset.getXAxisLabel()).append("\",\n");
        json.append("  \"yAxisLabel\": \"").append(dataset.getYAxisLabel()).append("\",\n");
        json.append("  \"dataPoints\": [\n");
        
        List<DataPoint> dataPoints = dataset.getDataPoints();
        for (int i = 0; i < dataPoints.size(); i++) {
            DataPoint dp = dataPoints.get(i);
            json.append("    {\n");
            json.append("      \"label\": \"").append(escapeJson(dp.getLabel())).append("\",\n");
            json.append("      \"value\": ").append(dp.getValue()).append(",\n");
            json.append("      \"category\": \"").append(escapeJson(dp.getCategory())).append("\"\n");
            json.append("    }");
            if (i < dataPoints.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        
        json.append("  ]\n");
        json.append("}\n");
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.print(json.toString());
        }
    }

    public static void exportChartAsSVG(JFreeChart chart, File file, int width, int height) throws IOException {
        // Simplified SVG export - in practice, you'd use a proper SVG library
        StringBuilder svg = new StringBuilder();
        svg.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        svg.append("<svg width=\"").append(width).append("\" height=\"").append(height).append("\" ");
        svg.append("xmlns=\"http://www.w3.org/2000/svg\">\n");
        svg.append("  <rect width=\"100%\" height=\"100%\" fill=\"white\"/>\n");
        svg.append("  <text x=\"50%\" y=\"50%\" text-anchor=\"middle\" dominant-baseline=\"middle\">\n");
        svg.append("    Chart exported as image (SVG export not implemented)\n");
        svg.append("  </text>\n");
        svg.append("</svg>");
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.print(svg.toString());
        }
    }

    private static String getImageFormat(String filename) {
        String extension = filename.substring(filename.lastIndexOf('.') + 1).toLowerCase();
        switch (extension) {
            case "png":
                return "PNG";
            case "jpg":
            case "jpeg":
                return "JPEG";
            case "gif":
                return "GIF";
            case "bmp":
                return "BMP";
            default:
                return "PNG";
        }
    }

    private static String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }

    public static void printChartInfo(JFreeChart chart, PrintStream out) {
        out.println("Chart Information:");
        out.println("Title: " + chart.getTitle().getText());
        out.println("Plot Type: " + chart.getPlot().getClass().getSimpleName());
        out.println("Legend: " + (chart.getLegend() != null ? "Present" : "Not present"));
    }
}
