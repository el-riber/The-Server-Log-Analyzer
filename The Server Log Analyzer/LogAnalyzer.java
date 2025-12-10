import java.io.*;
import java.util.*;

public class LogAnalyzer {

    public static void main(String[] args) {
        level1_filterErrors();
        level2_generateReport();
        level3_cleanLog();
    }

    // -------------------------
    // LEVEL 1: Filter ERROR logs
    // -------------------------
    private static void level1_filterErrors() {
        try (BufferedReader reader = new BufferedReader(new FileReader("server.log"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("errors.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("[ERROR]")) {
                    writer.write(line);
                    writer.newLine();
                }
            }

            System.out.println("Level 1 complete: errors.txt created.");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // -----------------------------------------
    // LEVEL 2: Parse message types & make report
    // -----------------------------------------
    private static void level2_generateReport() {
        Map<String, Integer> counts = new HashMap<>();
        counts.put("INFO", 0);
        counts.put("WARN", 0);
        counts.put("ERROR", 0);

        int total = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader("server.log"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                int left = line.indexOf('[');
                int right = line.indexOf(']');

                if (left != -1 && right != -1 && right > left) {
                    String level = line.substring(left + 1, right);
                    if (counts.containsKey(level)) {
                        counts.put(level, counts.get(level) + 1);
                        total++;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading server.log: " + e.getMessage());
        }

        // Write report.txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("report.txt"))) {

            writer.write("Server Log Analysis Report\n");
            writer.newLine();
            writer.write("INFO  : " + counts.get("INFO") + "\n");
            writer.write("WARN  : " + counts.get("WARN") + "\n");
            writer.write("ERROR : " + counts.get("ERROR") + "\n");
            writer.newLine();
            writer.write("Total Logs Processed: " + total);

            System.out.println("Level 2 complete: report.txt created.");

        } catch (IOException e) {
            System.out.println("Error writing report.txt: " + e.getMessage());
        }
    }

    // ------------------------------
    // LEVEL 3: Clean log (no dates)
    // ------------------------------
    private static void level3_cleanLog() {
        try (BufferedReader reader = new BufferedReader(new FileReader("server.log"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("clean.log"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                int left = line.indexOf('[');

                if (left != -1) {
                    String cleaned = line.substring(left);
                    writer.write(cleaned);
                    writer.newLine();
                }
            }

            System.out.println("Level 3 complete: clean.log created.");

        } catch (IOException e) {
            System.out.println("Error creating clean.log: " + e.getMessage());
        }
    }
}
