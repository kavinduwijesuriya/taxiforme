package org.example.util;

import javax.servlet.ServletContext;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class FileUtil {
    private static final Logger LOGGER = Logger.getLogger(FileUtil.class.getName());
    private static ServletContext context;

    public static void setServletContext(ServletContext ctx) {
        context = ctx;
    }

    private static String getFilePath(String filename) {
        // Hardcoding the new path
        String path = "/Users/kavinduwijesuriya/Downloads/TaxiForMe/TaxiForMe/src/main/webapp/data";
        File dir = new File(path);
        if (!dir.exists()) {
            LOGGER.info("Directory does not exist, creating: " + path);
            dir.mkdirs();
        }
        String fullPath = path + filename;
        LOGGER.info("Resolved file path: " + fullPath);
        return fullPath;
    }

    public static List<String> readAll(String filename) throws IOException {
        List<String> lines = new ArrayList<>();
        String filePath = getFilePath(filename);
        File file = new File(filePath);
        if (!file.exists()) {
            LOGGER.info("File does not exist, creating: " + filePath);
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            LOGGER.severe("Failed to read file: " + filePath + ", error: " + e.getMessage());
            throw e;
        }
        return lines;
    }

    public static void appendLine(String filename, String line) throws IOException {
        String filePath = getFilePath(filename);
        File file = new File(filePath);
        if (!file.exists()) {
            LOGGER.info("File does not exist, creating: " + filePath);
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(line);
            writer.newLine();
            LOGGER.info("Successfully wrote to file: " + filePath + ", line: " + line);
        } catch (IOException e) {
            LOGGER.severe("Failed to write to file: " + filePath + ", error: " + e.getMessage());
            throw e;
        }
    }

    public static void overwriteAll(String filename, List<String> lines) throws IOException {
        String filePath = getFilePath(filename);
        File file = new File(filePath);
        if (!file.exists()) {
            LOGGER.info("File does not exist, creating: " + filePath);
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
            LOGGER.info("Successfully overwrote file: " + filePath);
        } catch (IOException e) {
            LOGGER.severe("Failed to overwrite file: " + filePath + ", error: " + e.getMessage());
            throw e;
        }
    }
}