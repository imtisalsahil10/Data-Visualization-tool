package com.datavisualization.service;

import com.datavisualization.model.Dataset;
import com.datavisualization.model.DataPoint;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.awt.*;
import java.util.List;

public class ChartFactory {
    
    public enum ChartType {
        PIE_CHART,
        BAR_CHART,
        LINE_CHART,
        HISTOGRAM
    }

    public static JFreeChart createChart(Dataset dataset, ChartType chartType, String title) {
        switch (chartType) {
            case PIE_CHART:
                return createPieChart(dataset, title);
            case BAR_CHART:
                return createBarChart(dataset, title);
            case LINE_CHART:
                return createLineChart(dataset, title);
            case HISTOGRAM:
                return createHistogram(dataset, title);
            default:
                throw new IllegalArgumentException("Unsupported chart type: " + chartType);
        }
    }

    private static JFreeChart createPieChart(Dataset dataset, String title) {
        DefaultPieDataset pieDataset = new DefaultPieDataset();
        
        for (DataPoint dataPoint : dataset.getDataPoints()) {
            pieDataset.setValue(dataPoint.getLabel(), dataPoint.getValue());
        }

        JFreeChart chart = org.jfree.chart.ChartFactory.createPieChart(
                title,
                pieDataset,
                true,  // legend
                true,  // tooltips
                false  // urls
        );

        // Customize the plot
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setOutlineVisible(false);
        plot.setLabelFont(new Font("Arial", Font.PLAIN, 12));
        plot.setLabelGenerator(new org.jfree.chart.labels.StandardPieSectionLabelGenerator("{0}: {1} ({2})"));

        return chart;
    }

    private static JFreeChart createBarChart(Dataset dataset, String title) {
        DefaultCategoryDataset categoryDataset = new DefaultCategoryDataset();
        
        for (DataPoint dataPoint : dataset.getDataPoints()) {
            String category = dataPoint.getCategory() != null && !dataPoint.getCategory().isEmpty() 
                ? dataPoint.getCategory() 
                : "Default";
            categoryDataset.addValue(dataPoint.getValue(), category, dataPoint.getLabel());
        }

        JFreeChart chart = org.jfree.chart.ChartFactory.createBarChart(
                title,
                dataset.getXAxisLabel(),
                dataset.getYAxisLabel(),
                categoryDataset,
                PlotOrientation.VERTICAL,
                true,  // legend
                true,  // tooltips
                false  // urls
        );

        // Customize the renderer
        BarRenderer renderer = (BarRenderer) chart.getCategoryPlot().getRenderer();
        renderer.setSeriesPaint(0, new Color(79, 129, 189));
        renderer.setSeriesPaint(1, new Color(192, 80, 77));
        renderer.setSeriesPaint(2, new Color(155, 187, 89));
        renderer.setSeriesPaint(3, new Color(128, 100, 162));
        renderer.setSeriesPaint(4, new Color(247, 150, 70));

        return chart;
    }

    private static JFreeChart createLineChart(Dataset dataset, String title) {
        XYSeriesCollection dataset_xy = new XYSeriesCollection();
        
        // Group data by category if available
        if (dataset.hasCategories()) {
            List<String> categories = dataset.getCategories();
            for (String category : categories) {
                XYSeries series = new XYSeries(category);
                int index = 0;
                for (DataPoint dataPoint : dataset.getDataPoints()) {
                    if (category.equals(dataPoint.getCategory())) {
                        series.add(index++, dataPoint.getValue());
                    }
                }
                if (!series.isEmpty()) {
                    dataset_xy.addSeries(series);
                }
            }
        } else {
            // Single series
            XYSeries series = new XYSeries("Values");
            int index = 0;
            for (DataPoint dataPoint : dataset.getDataPoints()) {
                series.add(index++, dataPoint.getValue());
            }
            dataset_xy.addSeries(series);
        }

        JFreeChart chart = org.jfree.chart.ChartFactory.createXYLineChart(
                title,
                dataset.getXAxisLabel(),
                dataset.getYAxisLabel(),
                dataset_xy,
                PlotOrientation.VERTICAL,
                true,  // legend
                true,  // tooltips
                false  // urls
        );

        // Customize the renderer
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setSeriesPaint(0, new Color(79, 129, 189));
        renderer.setSeriesPaint(1, new Color(192, 80, 77));
        renderer.setSeriesPaint(2, new Color(155, 187, 89));
        renderer.setSeriesPaint(3, new Color(128, 100, 162));
        renderer.setSeriesPaint(4, new Color(247, 150, 70));
        renderer.setSeriesShapesVisible(0, true);
        renderer.setSeriesShapesVisible(1, true);
        renderer.setSeriesShapesVisible(2, true);
        renderer.setSeriesShapesVisible(3, true);
        renderer.setSeriesShapesVisible(4, true);

        XYPlot plot = (XYPlot) chart.getPlot();
        plot.setRenderer(renderer);
        plot.setBackgroundPaint(Color.WHITE);

        return chart;
    }

    private static JFreeChart createHistogram(Dataset dataset, String title) {
        // For histogram, we'll create a bar chart with binned data
        DefaultCategoryDataset categoryDataset = new DefaultCategoryDataset();
        
        // Simple binning - you can make this more sophisticated
        double min = dataset.getMinValue();
        double max = dataset.getMaxValue();
        int numBins = Math.min(10, dataset.getDataPoints().size());
        double binWidth = (max - min) / numBins;
        
        int[] bins = new int[numBins];
        for (DataPoint dataPoint : dataset.getDataPoints()) {
            int binIndex = (int) ((dataPoint.getValue() - min) / binWidth);
            if (binIndex >= numBins) binIndex = numBins - 1;
            if (binIndex < 0) binIndex = 0;
            bins[binIndex]++;
        }
        
        for (int i = 0; i < numBins; i++) {
            double binStart = min + i * binWidth;
            double binEnd = min + (i + 1) * binWidth;
            String binLabel = String.format("%.1f-%.1f", binStart, binEnd);
            categoryDataset.addValue(bins[i], "Frequency", binLabel);
        }

        JFreeChart chart = org.jfree.chart.ChartFactory.createBarChart(
                title,
                "Value Range",
                "Frequency",
                categoryDataset,
                PlotOrientation.VERTICAL,
                false,  // legend
                true,   // tooltips
                false   // urls
        );

        // Customize the renderer
        BarRenderer renderer = (BarRenderer) chart.getCategoryPlot().getRenderer();
        renderer.setSeriesPaint(0, new Color(79, 129, 189));

        return chart;
    }
}
