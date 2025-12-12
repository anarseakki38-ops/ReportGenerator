package org.example;

import org.example.utill.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.*;

@SpringBootApplication
public class ReportGenerator implements CommandLineRunner {

    private final QueryService queryService;

    @Value("${sql.in.folder}")
    private String inputFolderPath;

    @Value("${sql.out.folder}")
    private String outputFolderPath;

    @Value("${sql.from.date}")
    private String fromDate;

    @Value("${sql.to.date}")
    private String toDate;

    @Value("${sql.log.folder}")
    private String logFolder;

    public ReportGenerator(QueryService queryService) {
        this.queryService = queryService;
    }

    public static void main(String[] args) {
        SpringApplication.run(ReportGenerator.class, args);
    }

    @Override
    public void run(String... args) {
        // Not used; execution handled by DynamicScheduler
    }

    // Method triggered dynamically by scheduler
    public void executeReports() {
        Logger.init(logFolder);
        Logger.log("===== Starting Report Execution =====");

        try {
            Logger.log("Connecting to database...");
            Logger.log("Connected to database.");

            File inputFolder = new File(inputFolderPath);
            if (!inputFolder.exists() || !inputFolder.isDirectory()) {
                Logger.log("Input folder does not exist: " + inputFolderPath);
                return;
            }

            // Create today’s output folder (yyyyMMdd)
            String todayFolderName = new SimpleDateFormat("yyyyMMdd").format(new Date());
            File outputFolder = new File(outputFolderPath, todayFolderName);
            if (!outputFolder.exists()) {
                outputFolder.mkdirs();
                Logger.log("Created today’s output folder: " + outputFolder.getAbsolutePath());
            }

            File[] txtFiles = inputFolder.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));
            if (txtFiles == null || txtFiles.length == 0) {
                Logger.log("No SQL files found in input folder: " + inputFolder.getAbsolutePath());
                return;
            }

            for (File file : txtFiles) {
                Logger.log("Processing file: " + file.getName());
                processFile(file, outputFolder.getAbsolutePath(), fromDate, toDate);
            }

            Logger.log("All queries executed. CSV files saved in: " + outputFolder.getAbsolutePath());

        } catch (Exception e) {
            Logger.log("Unexpected error: " + e.getMessage());
        } finally {
            Logger.log("===== Report Execution Finished =====");
            Logger.close();
        }
    }

    private void processFile(File file, String outputFolderPath, String fromDate, String toDate) {
        try {
            List<String> lines = Files.readAllLines(file.toPath());
            StringBuilder queryBuilder = new StringBuilder();
            int queryCount = 1;
            boolean hasQuery = false;

            for (String line : lines) {
                line = line.trim();
                if ("END".equalsIgnoreCase(line)) {
                    String query = queryBuilder.toString().trim();
                    if (!query.isEmpty()) {
                        hasQuery = true;
                        writeCsvForQuery(file.getName(), queryCount, query, outputFolderPath, fromDate, toDate);
                        queryCount++;
                    }
                    queryBuilder.setLength(0);
                } else {
                    queryBuilder.append(line).append(" ");
                }
            }

            // Last query
            String lastQuery = queryBuilder.toString().trim();
            if (!lastQuery.isEmpty()) {
                hasQuery = true;
                writeCsvForQuery(file.getName(), queryCount, lastQuery, outputFolderPath, fromDate, toDate);
            }

            if (!hasQuery) {
                Logger.log("File " + file.getName() + " does not contain any queries.");
            }

        } catch (Exception e) {
            Logger.log("Error processing file " + file.getName() + ": " + e.getMessage());
        }
    }

    private void writeCsvForQuery(String fileName, int queryNumber, String query,
                                  String outputFolderPath, String fromDate, String toDate) {
        try {
            List<Map<String, Object>> result = queryService.runQuery(query, fromDate, toDate);

            if (result.isEmpty()) {
                Logger.log("Query returned no data for file " + fileName + ", query " + queryNumber);
                return;
            }

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String baseName = fileName.replace(".txt", "");
            String csvFileName = baseName + "_" + queryNumber + "_" + timestamp + ".csv";
            File csvFile = new File(outputFolderPath, csvFileName);

            try (PrintWriter pw = new PrintWriter(new FileWriter(csvFile))) {
                Set<String> headers = result.get(0).keySet();
                pw.println(String.join(",", headers));
                for (Map<String, Object> row : result) {
                    List<String> rowValues = new ArrayList<>();
                    for (String header : headers) {
                        Object val = row.get(header);
                        rowValues.add(val != null ? val.toString().replace(",", " ") : "");
                    }
                    pw.println(String.join(",", rowValues));
                }
            }

            Logger.log("CSV saved: " + csvFile.getAbsolutePath());

        } catch (Exception e) {
            Logger.log("Error executing query in file " + fileName + ": " + e.getMessage());
        }
    }
}