# FileReadWrite

A Java-based utility for reading files and generating statistical reports using NIO.2 and Streams. This project demonstrates modern Java file I/O operations with practical text analysis functionality.

## 📋 Overview

**FileReadWrite** is an educational project that showcases how to effectively use Java's NIO.2 (New I/O) API and Stream processing to read files, analyze their content, and generate comprehensive reports. The application processes text files and produces detailed statistics including line count, word count, and character count.

## ✨ Features

- **File Reading**: Efficiently reads files using Java NIO.2 (`java.nio.file` package)
- **Stream Processing**: Leverages Java 8+ Streams for functional-style data processing
- **Statistical Analysis**: Generates detailed reports with:
  - Total number of lines
  - Total number of words
  - Total number of characters
- **Report Generation**: Creates formatted output reports with file metadata
- **Modern Java Best Practices**: Uses try-with-resources and proper resource management

## 🏗️ Project Structure

FIleReadWrite/ ├── src/ # Source code directory (Java files) ├── bin/ # Compiled output directory ├── lib/ # Dependencies (if any) ├── .vscode/ # VS Code configuration ├── inputbefore.txt # Sample input file ├── output.txt # Sample report output └── README.md # This file

Code

## 📦 Dependencies

This project uses standard Java libraries:
- **Java 7+**: For NIO.2 (`java.nio.file.*`)
- **Java 8+**: For Streams API (`java.util.stream.*`)

No external dependencies required.

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- VS Code with Java Extension Pack (optional, but recommended)

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/Pluggamaro/FIleReadWrite.git
   cd FIleReadWrite
Compile the Java source code:

bash
javac -d bin src/*.java
Run the application:

bash
java -cp bin MainClassName
(Replace MainClassName with the actual entry point class name)

💡 Usage Example
The application takes a text file as input and generates a report. Based on the sample files:

Input File (inputbefore.txt):

Code
This is Codveda!
This is back to basics!

We are using NIO.2 and Streams.
Reading files and writing to them in an internship is fun.
   
goodbye Codvedian!
Output Report (output.txt):

Code
--REPORT--
Source File: C:\Users\acer\Documents\Ama Veda\FIleReadWrite\inputbefore.txt

Total Lines: 7.0
Total Words: 28.0
Total Characters: 149.0
🔧 How It Works
File Reading: Uses Files.lines() or Files.readAllLines() from NIO.2 to read file content
Stream Processing: Processes lines through Java Streams to:
Count total lines
Split lines into words and count them
Count total characters
Report Generation: Formats and writes results to an output file with metadata
📚 Key Concepts Demonstrated
NIO.2 Benefits
Non-blocking I/O: Better performance for large files
Path API: More flexible file path handling
Atomic Operations: Safe file operations with built-in error handling
File Attributes: Easy access to file metadata
Stream Processing Benefits
Functional Style: Declarative code using lambda expressions
Lazy Evaluation: Efficient processing of large datasets
Chainable Operations: Readable, composable transformations
Parallel Processing: Built-in support for parallel streams (if needed)
📖 Code Example
A typical file reading and analysis pattern:

Java
import java.nio.file.*;
import java.util.stream.Stream;

public class FileAnalyzer {
    public static void analyzeFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        
        try (Stream<String> lines = Files.lines(path)) {
            long lineCount = lines.count();
            System.out.println("Total Lines: " + lineCount);
        }
    }
}
🎓 Learning Resources
This project is ideal for learning:

Modern Java file I/O using NIO.2
Stream API and functional programming in Java
Exception handling with try-with-resources
Text processing and analysis
Report generation
🔒 Best Practices Applied
✓ Uses try-with-resources for automatic resource cleanup
✓ Proper exception handling for I/O operations
✓ Explicit character encoding specification
✓ Memory-efficient stream processing
✓ Clear separation of concerns (reading, processing, reporting)

📝 License
This project is open source and available for educational purposes.

👨‍💻 Author
Pluggamaro - Created as part of learning Java NIO.2 and Streams during an internship experience.

🤝 Contributing
Feel free to fork this repository, submit issues, and create pull requests for improvements or additional features!

Potential Enhancements
Add more statistical metrics (average word length, sentence count, etc.)
Support for batch processing multiple files
Configurable report formats (JSON, XML, CSV)
Performance benchmarking
Command-line argument parsing
Unit tests for edge cases
📞 Support
For questions or issues, please open an issue on the GitHub repository.

Last Updated: April 14, 2026
Language: Java
Repository: Pluggamaro/FIleReadWrite
