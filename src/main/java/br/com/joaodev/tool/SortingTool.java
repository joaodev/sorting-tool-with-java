package br.com.joaodev.tool;

import java.util.*;
import java.io.*;

public class SortingTool {
    public void process(Config config, Scanner scanner, PrintStream out) {
        if (config.dataType.equals("long")) {
            processLong(config, scanner, out);
        } else if (config.dataType.equals("word")) {
            processWord(config, scanner, out);
        } else if (config.dataType.equals("line")) {
            processLine(config, scanner, out);
        }
    }

    private void processLong(Config config, Scanner scanner, PrintStream out) {
        List<Long> list = new ArrayList<>();
        Map<Long, Integer> map = new HashMap<>();
        while (scanner.hasNext()) {
            if (scanner.hasNextLong()) {
                long num = scanner.nextLong();
                list.add(num);
                map.put(num, map.getOrDefault(num, 0) + 1);
            } else {
                String invalid = scanner.next();
                System.out.printf("\"%s\" is not a long. It will be skipped.\n", invalid);
            }
        }
        if (config.sortingType.equals("natural")) {
            Collections.sort(list);
            out.printf("Total numbers: %d.\n", list.size());
            out.print("Sorted data:");
            for (long num : list) {
                out.print(" " + num);
            }
            out.println();
        } else { // byCount
            List<Map.Entry<Long, Integer>> entries = new ArrayList<>(map.entrySet());
            entries.sort(Comparator.comparing((Map.Entry<Long, Integer> e) -> e.getValue()).thenComparing(e -> e.getKey()));
            out.printf("Total numbers: %d.\n", list.size());
            for (Map.Entry<Long, Integer> entry : entries) {
                long num = entry.getKey();
                int count = entry.getValue();
                int percent = Math.round((float) count / list.size() * 100);
                out.printf("%d: %d time(s), %d%%\n", num, count, percent);
            }
        }
    }

    private void processWord(Config config, Scanner scanner, PrintStream out) {
        List<String> list = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        while (scanner.hasNext()) {
            String word = scanner.next();
            list.add(word);
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        if (config.sortingType.equals("natural")) {
            Collections.sort(list);
            out.printf("Total words: %d.\n", list.size());
            out.print("Sorted data:");
            for (String word : list) {
                out.print(" " + word);
            }
            out.println();
        } else { // byCount
            List<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
            entries.sort(Comparator.comparing((Map.Entry<String, Integer> e) -> e.getValue()).thenComparing(e -> e.getKey()));
            out.printf("Total words: %d.\n", list.size());
            for (Map.Entry<String, Integer> entry : entries) {
                String word = entry.getKey();
                int count = entry.getValue();
                int percent = Math.round((float) count / list.size() * 100);
                out.printf("%s: %d time(s), %d%%\n", word, count, percent);
            }
        }
    }

    private void processLine(Config config, Scanner scanner, PrintStream out) {
        List<String> list = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            list.add(line);
            map.put(line, map.getOrDefault(line, 0) + 1);
        }
        if (config.sortingType.equals("natural")) {
            Collections.sort(list);
            out.printf("Total lines: %d.\n", list.size());
            out.println("Sorted data:");
            for (String line : list) {
                out.println(line);
            }
        } else { // byCount
            List<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
            entries.sort(Comparator.comparing((Map.Entry<String, Integer> e) -> e.getValue()).thenComparing(e -> e.getKey()));
            out.printf("Total lines: %d.\n", list.size());
            for (Map.Entry<String, Integer> entry : entries) {
                String line = entry.getKey();
                int count = entry.getValue();
                int percent = Math.round((float) count / list.size() * 100);
                out.printf("%s: %d time(s), %d%%\n", line, count, percent);
            }
        }
    }
}
