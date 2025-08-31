# Data Visualization Tool - Demo Guide

This guide will walk you through the key features of the Data Visualization Tool with step-by-step instructions.

## Getting Started

### 1. Launch the Application
- Run the application using: `mvn javafx:run`
- The application will open with sample data loaded
- You'll see a pie chart displaying the sample data

### 2. Understanding the Interface

The application has three main areas:
- **Left Panel**: Data input table and controls
- **Center Panel**: Chart display and customization options
- **Bottom**: Status bar showing current operations

## Feature Demonstrations

### Demo 1: Chart Types

**Objective**: Explore different chart types with the same data

1. **Pie Chart** (Default)
   - Observe how the sample data is displayed as proportions
   - Notice the legend showing categories and values

2. **Bar Chart**
   - Select "Bar Chart" from the Chart Type dropdown
   - See how data is grouped by categories
   - Notice the X and Y axis labels

3. **Line Chart**
   - Select "Line Chart" from the Chart Type dropdown
   - Observe the trend visualization
   - See how categories are represented as different lines

4. **Histogram**
   - Select "Histogram" from the Chart Type dropdown
   - Notice how values are grouped into bins
   - See the frequency distribution

### Demo 2: Data Manipulation

**Objective**: Learn how to modify data and see real-time updates

1. **Add New Data**
   - Click "Add Row" button
   - Edit the new row: Label = "New Product", Value = 175, Category = "Category 4"
   - Watch the chart update automatically

2. **Edit Existing Data**
   - Double-click on any cell in the data table
   - Change the value of "Product A" from 150 to 300
   - Observe the chart update in real-time

3. **Remove Data**
   - Select a row in the table
   - Click "Remove Row" button
   - See the chart update immediately

### Demo 3: Chart Customization

**Objective**: Customize chart appearance and labels

1. **Change Chart Title**
   - In the Title field, type "Sales Performance Analysis"
   - Watch the chart title update

2. **Customize Axis Labels**
   - Set X-Axis to "Products"
   - Set Y-Axis to "Sales Volume"
   - Observe the axis labels change

3. **Switch Chart Types**
   - Try different chart types with the same data
   - Notice how the same data looks different in each visualization

### Demo 4: Data Import

**Objective**: Import data from external sources

1. **Import CSV File**
   - Go to File → Import CSV
   - Select the `sample_data.csv` file included with the project
   - Observe how the data is loaded and displayed

2. **Create Your Own CSV**
   - Create a CSV file with columns: Label, Value, Category
   - Add some sample data
   - Import it into the application

### Demo 5: Data Export

**Objective**: Export charts and data

1. **Export Chart as Image**
   - Click "Export Chart" button
   - Choose PNG format
   - Save the chart as an image file

2. **Export Data**
   - Go to File → Export Data
   - Choose CSV format
   - Save your data for use in other applications

### Demo 6: Sample Data

**Objective**: Explore built-in sample datasets

1. **Load Sample Data**
   - Click "Load Sample Data" button
   - Observe the predefined dataset
   - Try different chart types with this data

2. **Clear and Start Fresh**
   - Click "Clear Data" button
   - Confirm the action
   - Start with an empty dataset

## Advanced Features

### Real-Time Updates
- Any change to the data table immediately updates the chart
- No need to click "refresh" or "update" buttons
- Perfect for live data monitoring scenarios

### Data Validation
- The application validates numeric values
- Invalid data is highlighted or rejected
- Error messages guide users to correct issues

### Professional Styling
- Modern, clean interface design
- Responsive layout that adapts to window size
- Professional color scheme and typography

## Use Cases

### Business Analytics
- Sales performance visualization
- Market share analysis
- Revenue trend tracking
- Product comparison charts

### Educational Purposes
- Teaching data visualization concepts
- Student project demonstrations
- Statistical analysis examples
- Interactive learning tool

### Research and Reporting
- Data presentation for reports
- Research findings visualization
- Statistical data analysis
- Publication-ready charts

## Tips and Best Practices

### Choosing the Right Chart Type
- **Pie Chart**: Use for showing proportions of a whole
- **Bar Chart**: Use for comparing quantities across categories
- **Line Chart**: Use for showing trends over time
- **Histogram**: Use for showing frequency distributions

### Data Organization
- Use meaningful labels for better understanding
- Group related data with categories
- Ensure data is clean and consistent
- Use appropriate number formats

### Export Quality
- Use PNG for best quality images
- Use SVG for scalable vector graphics
- Use CSV for data portability
- Use JSON for structured data exchange

## Troubleshooting Demo Issues

### Chart Not Displaying
- Ensure you have data in the table
- Check that values are numeric
- Try switching chart types

### Import Not Working
- Verify CSV file format (Label, Value, Category)
- Check file encoding (UTF-8 recommended)
- Ensure file is not corrupted

### Export Failing
- Check write permissions in target directory
- Ensure sufficient disk space
- Verify file extension matches chosen format

---

**Enjoy exploring the Data Visualization Tool! 📊✨**
