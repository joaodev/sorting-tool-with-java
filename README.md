# Sorting Tool with Java

A command-line utility written in Java that sorts data from standard input or files. It supports sorting words, lines, and long integers, with options for natural sorting or sorting by frequency count.

## Features

- **Data Types**: Sort words, lines, or long integers
- **Sorting Modes**: Natural sorting or by count (frequency)
- **Input/Output**: Read from stdin or files, write to stdout or files
- **Error Handling**: Skips invalid data with warnings

## Usage

### Command Line Options

- `-dataType <type>`: Specify data type to sort (`word`, `line`, or `long`). Default: `word`
- `-sortingType <type>`: Specify sorting type (`natural` or `byCount`). Default: `natural`
- `-inputFile <file>`: Read input from specified file instead of stdin
- `-outputFile <file>`: Write output to specified file instead of stdout

### Examples

#### Sort words naturally from stdin
```bash
echo "apple banana apple" | java -cp target/classes br.com.joaodev.tool.Main
```

#### Sort lines by count from a file
```bash
java -cp target/classes br.com.joaodev.tool.Main -dataType line -sortingType byCount -inputFile input.txt
```

#### Sort long integers naturally and save to file
```bash
java -cp target/classes br.com.joaodev.tool.Main -dataType long -sortingType natural -inputFile numbers.txt -outputFile sorted.txt
```

## Building

This project uses Maven. To build:

```bash
mvn clean compile
```

## Running

After building, run the main class:

```bash
java -cp target/classes br.com.joaodev.tool.Main [options]
```

## Output Format

### Natural Sorting
- **Words/Longs**: `Total words: X. Sorted data: item1 item2 ...`
- **Lines**: `Total lines: X. Sorted data:` followed by each line

### By Count Sorting
- **All types**: `Total items: X.` followed by each item with count and percentage
  - Format: `item: count time(s), percentage%`

## Requirements

- Java 25 or higher
- Maven for building
