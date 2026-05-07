package com.group121.ticketing_system.util;

import org.springframework.stereotype.Component;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class FileUtil {

    // Folder name
    private static final String DATA_FOLDER = "data/";

    // Create file if it does not exist
    public void createFile(String fileName) {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(DATA_FOLDER + fileName);

        try {

            if (!file.exists()) {
                file.createNewFile();
            }

        } catch (IOException e) {
            System.out.println("Error creating file");
        }
    }

    // Read all lines from file
    public List<String> readFile(String fileName) {

        createFile(fileName);

        List<String> lines = new ArrayList<>();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(DATA_FOLDER + fileName)
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error reading file");
        }

        return lines;
    }

    // Add one line to file
    public void addLine(String fileName, String line) {

        createFile(fileName);

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(DATA_FOLDER + fileName, true)
                    );

            writer.write(line);
            writer.newLine();

            writer.close();

        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }

    // Replace all content in file
    public void saveLines(String fileName, List<String> lines) {

        createFile(fileName);

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(DATA_FOLDER + fileName)
                    );

            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    // Generate report ID
    public String generateId() {

        return "REP-" + System.currentTimeMillis();
    }

    // Current date and time
    public String getCurrentDateTime() {

        SimpleDateFormat format =
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        return format.format(new Date());
    }
}
