package br.com.joaodev.tool;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(final String[] args) {
        Config config = ArgsParser.parse(args);
        if (config == null) {
            return;
        }
        PrintStream out = System.out;
        if (config.outputFile != null) {
            try {
                out = new PrintStream(new File(config.outputFile));
            } catch (FileNotFoundException e) {
                System.out.println("Output file cannot be created or written to.");
                return;
            }
        }
        Scanner scanner;
        if (config.inputFile != null) {
            try {
                scanner = new Scanner(new File(config.inputFile));
            } catch (FileNotFoundException e) {
                System.out.println("Input file not found.");
                return;
            }
        } else {
            scanner = new Scanner(System.in);
        }
        SortingTool tool = new SortingTool();
        tool.process(config, scanner, out);
        scanner.close();
        if (out != System.out) {
            out.close();
        }
    }
}
