# Data Visualization Tool

A comprehensive Java desktop application for creating interactive data visualizations including pie charts, bar graphs, line charts, and histograms.

## Features

### Core Functionality
- **Multiple Chart Types**: Pie charts, bar charts, line graphs, and histograms
- **Interactive Data Input**: Editable table interface for manual data entry
- **Real-time Updates**: Changes in data are instantly reflected in visualizations
- **Customizable UI**: Choose chart types, labels, colors, and styling

### Data Import/Export
- **CSV Import**: Load data from CSV files
- **Excel Import**: Import data from Excel (.xlsx, .xls) files
- **Database Integration**: Connect to MySQL/PostgreSQL databases
- **Export Options**: Save charts as PNG, JPEG, PDF, or SVG
- **Data Export**: Export data as CSV or JSON

### Advanced Features
- **Dynamic Chart Updates**: Real-time visualization updates
- **Sample Data**: Built-in sample datasets for testing
- **Professional UI**: Modern, responsive interface
- **Data Validation**: Input validation and error handling

## Technology Stack

- **Java 11+**: Core application language
- **JavaFX**: Modern GUI framework
- **JFreeChart**: Professional charting library
- **Apache POI**: Excel file handling
- **OpenCSV**: CSV file processing
- **MySQL Connector**: Database connectivity
- **Maven**: Build and dependency management

## Installation

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Build Instructions

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd data-visualization-tool-java
   ```

2. **Build the project**:
   ```bash
   mvn clean compile
   ```

3. **Run the application**:
   ```bash
   mvn javafx:run
   ```

### Alternative: Create Executable JAR

1. **Package the application**:
   ```bash
   mvn clean package
   ```

2. **Run the JAR file**:
   ```bash
   java -jar target/data-visualization-tool-1.0.0.jar
   ```

## Usage Guide

### Getting Started

1. **Launch the application** - The main window will open with a sample dataset loaded
2. **View the chart** - The center panel displays the current visualization
3. **Modify data** - Use the left panel table to edit data points
4. **Change chart type** - Select different chart types from the dropdown

### Data Input Methods

#### Manual Entry
1. Click "Add Row" to add new data points
2. Edit values directly in the table
3. Use "Remove Row" to delete selected entries
4. Click "Clear Data" to start fresh

#### File Import
1. Go to **File → Import CSV** or **File → Import Excel**
2. Select your data file
3. The application will automatically parse and display the data

#### Sample Data
1. Click "Load Sample Data" to use built-in examples
2. Perfect for testing different chart types

### Chart Customization

#### Chart Types
- **Pie Chart**: Shows proportions of a whole
- **Bar Chart**: Compares quantities across categories
- **Line Chart**: Shows trends over time or sequences
- **Histogram**: Displays frequency distribution

#### Customization Options
- **Title**: Set custom chart titles
- **Axis Labels**: Customize X and Y axis labels
- **Categories**: Use the category column for grouped data

### Export Options

#### Chart Export
1. Click "Export Chart" button
2. Choose format: PNG, JPEG, PDF, or SVG
3. Select save location and filename

#### Data Export
1. Go to **File → Export Data**
2. Choose CSV or JSON format
3. Save your data for use in other applications

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/datavisualization/
│   │       ├── Main.java                 # Application entry point
│   │       ├── controller/
│   │       │   └── MainController.java   # UI controller
│   │       ├── model/
│   │       │   ├── DataPoint.java        # Data point model
│   │       │   └── Dataset.java          # Dataset model
│   │       └── service/
│   │           ├── ChartFactory.java     # Chart creation service
│   │           ├── DataImportService.java # Data import service
│   │           └── ExportService.java    # Export service
│   └── resources/
│       ├── fxml/
│       │   └── MainWindow.fxml          # UI layout
│       └── css/
│           └── styles.css               # Application styling
```

## Learning Outcomes

This project demonstrates:

### GUI Programming in Java
- JavaFX application development
- Event-driven programming
- UI component management
- Responsive design principles

### Data Handling and Validation
- Input validation techniques
- Data transformation
- Error handling and user feedback
- Real-time data updates

### Third-party Library Integration
- JFreeChart for professional charting
- Apache POI for Excel file processing
- OpenCSV for CSV file handling
- Database connectivity with JDBC

### Software Architecture
- MVC (Model-View-Controller) pattern
- Service-oriented architecture
- Separation of concerns
- Modular design principles

## Troubleshooting

### Common Issues

1. **JavaFX not found**: Ensure you're using Java 11+ with JavaFX modules
2. **Chart not displaying**: Check that data is properly loaded and valid
3. **Import errors**: Verify file format and data structure
4. **Export failures**: Ensure write permissions in target directory

### Performance Tips

- Use appropriate chart types for your data
- Limit data points for better performance
- Close unused applications to free memory
- Use PNG format for best quality/size ratio

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For questions or issues:
1. Check the troubleshooting section
2. Review the code comments
3. Create an issue in the repository
4. Contact the development team

---

**Happy Visualizing! 📊📈**
