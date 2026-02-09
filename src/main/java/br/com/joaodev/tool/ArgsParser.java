package br.com.joaodev.tool;

public class ArgsParser {
    public static Config parse(String[] args) {
        Config config = new Config();
        boolean validArgs = true;
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-dataType")) {
                if (i + 1 < args.length) {
                    config.dataType = args[i + 1];
                    i++;
                } else {
                    System.out.println("No data type defined!");
                    validArgs = false;
                }
            } else if (args[i].equals("-sortingType")) {
                if (i + 1 < args.length) {
                    config.sortingType = args[i + 1];
                    i++;
                } else {
                    System.out.println("No sorting type defined!");
                    validArgs = false;
                }
            } else if (args[i].equals("-inputFile")) {
                if (i + 1 < args.length) {
                    config.inputFile = args[i + 1];
                    i++;
                } else {
                    System.out.println("No input file defined!");
                    validArgs = false;
                }
            } else if (args[i].equals("-outputFile")) {
                if (i + 1 < args.length) {
                    config.outputFile = args[i + 1];
                    i++;
                } else {
                    System.out.println("No output file defined!");
                    validArgs = false;
                }
            } else if (args[i].startsWith("-")) {
                System.out.printf("\"%s\" is not a valid parameter. It will be skipped.\n", args[i]);
            }
        }
        if (!validArgs) {
            return null;
        }
        return config;
    }
}
