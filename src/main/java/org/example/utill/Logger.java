package org.example.utill;


import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {

    private static String logFolder = "Logs"; // default
    private static PrintWriter writer;
    private static String todayFileName = "";

    public static void init(String folder) {
        try {
            logFolder = folder;

            File dir = new File(logFolder);
            if (!dir.exists()) dir.mkdirs();

            // Daily file name
            String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            todayFileName = "log_" + today + ".txt";

            File logFile = new File(dir, todayFileName);

            // append = true
            writer = new PrintWriter(new FileWriter(logFile, true), true);

            writer.println("=====================================");
            writer.println("Log Started: " +
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            writer.println("=====================================");
            writer.flush();

        } catch (Exception e) {
            System.out.println("Logger Init Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void log(String message) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            String logMsg = "[" + timestamp + "] " + message;

            System.out.println(logMsg);

            if (writer != null) {
                writer.println(logMsg);
                writer.flush();
            }

        } catch (Exception e) {
            System.out.println("Logger Write Error: " + e.getMessage());
        }
    }

    public static void close() {
        try {
            if (writer != null) {
                writer.println("=====================================");
                writer.println("Execution Ended: " +
                        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                writer.println("=====================================");
                writer.flush();
                writer.close();
            }
        } catch (Exception e) {
            System.out.println("Logger Close Error: " + e.getMessage());
        }
    }
}
