# Development Setup Guide

This guide will help you set up the development environment for the Data Visualization Tool.

## Prerequisites

### 1. Java Development Kit (JDK)
- **Version**: Java 11 or higher
- **Download**: [Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
- **Installation**: Follow the installer instructions for your operating system

**Verify Installation**:
```bash
java -version
javac -version
```

### 2. Apache Maven
- **Version**: 3.6 or higher
- **Download**: [Maven Official Site](https://maven.apache.org/download.cgi)
- **Installation**:
  1. Extract the downloaded archive to a directory (e.g., `C:\Program Files\Apache\maven`)
  2. Add the `bin` directory to your system PATH
  3. Restart your terminal/command prompt

**Verify Installation**:
```bash
mvn -version
```

### 3. IDE (Optional but Recommended)
Choose one of the following:

#### IntelliJ IDEA
- **Download**: [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/)
- **Setup**: 
  1. Install IntelliJ IDEA
  2. Open the project folder
  3. IntelliJ will automatically detect the Maven project
  4. Wait for dependencies to download

#### Eclipse
- **Download**: [Eclipse IDE for Java Developers](https://www.eclipse.org/downloads/)
- **Setup**:
  1. Install Eclipse
  2. Import the project as a Maven project
  3. Wait for dependencies to download

#### Visual Studio Code
- **Download**: [VS Code](https://code.visualstudio.com/)
- **Extensions**: Install Java Extension Pack
- **Setup**:
  1. Open the project folder
  2. Install recommended extensions
  3. Wait for Java language server to initialize

## Project Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd data-visualization-tool-java
```

### 2. Build the Project
```bash
mvn clean compile
```

### 3. Run the Application
```bash
mvn javafx:run
```

## Project Structure

```
data-visualization-tool-java/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/datavisualization/
│       │       ├── Main.java                 # Application entry point
│       │       ├── controller/
│       │       │   └── MainController.java   # UI controller
│       │       ├── model/
│       │       │   ├── DataPoint.java        # Data point model
│       │       │   └── Dataset.java          # Dataset model
│       │       └── service/
│       │           ├── ChartFactory.java     # Chart creation service
│       │           ├── DataImportService.java # Data import service
│       │           └── ExportService.java    # Export service
│       └── resources/
│           ├── fxml/
│           │   └── MainWindow.fxml          # UI layout
│           └── css/
│               └── styles.css               # Application styling
├── pom.xml                                  # Maven configuration
├── README.md                                # Project documentation
├── SETUP.md                                 # This file
├── run.bat                                  # Windows run script
└── sample_data.csv                          # Sample data for testing
```

## Dependencies

The project uses the following main dependencies:

- **JavaFX**: Modern GUI framework
- **JFreeChart**: Professional charting library
- **Apache POI**: Excel file handling
- **OpenCSV**: CSV file processing
- **MySQL Connector**: Database connectivity
- **Jackson**: JSON processing

All dependencies are managed by Maven and will be automatically downloaded when you build the project.

## Troubleshooting

### Common Issues

#### 1. JavaFX Module Not Found
**Error**: `Error: JavaFX runtime components are missing`
**Solution**: 
- Ensure you're using Java 11+ with JavaFX
- The Maven JavaFX plugin should handle this automatically

#### 2. Maven Dependencies Not Downloading
**Error**: `Could not resolve dependencies`
**Solution**:
- Check your internet connection
- Try running `mvn clean install -U` to force update dependencies
- Check Maven settings.xml for proxy configuration

#### 3. Compilation Errors
**Error**: `Cannot find symbol`
**Solution**:
- Ensure all source files are in the correct package structure
- Run `mvn clean compile` to rebuild
- Check that all imports are correct

#### 4. Runtime Errors
**Error**: `Exception in Application start method`
**Solution**:
- Check that FXML files are in the correct location
- Verify CSS file paths
- Check console for detailed error messages

### IDE-Specific Issues

#### IntelliJ IDEA
- **JavaFX not working**: Install JavaFX plugin
- **Maven sync issues**: Refresh Maven project (Ctrl+Shift+O)

#### Eclipse
- **JavaFX not found**: Install e(fx)clipse plugin
- **Maven issues**: Update Maven project (Alt+F5)

#### VS Code
- **Java not detected**: Install Java Extension Pack
- **Maven not working**: Install Maven for Java extension

## Development Workflow

### 1. Making Changes
1. Create a feature branch: `git checkout -b feature-name`
2. Make your changes
3. Test thoroughly
4. Commit changes: `git commit -m "Description of changes"`
5. Push to remote: `git push origin feature-name`

### 2. Testing
- Run the application: `mvn javafx:run`
- Test all chart types
- Test import/export functionality
- Test with sample data

### 3. Building for Distribution
```bash
mvn clean package
```
This creates a runnable JAR file in the `target/` directory.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Ensure the application builds and runs correctly
6. Submit a pull request

## Support

If you encounter issues:
1. Check this setup guide
2. Review the README.md file
3. Check the troubleshooting section
4. Create an issue in the repository

---

**Happy Coding! 🚀**
