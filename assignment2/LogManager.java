package assignment2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LogManager {

    private final List<String> logs = new ArrayList<>();

    public void logStart(String userName) {
        logs.add("Start:" + userName);
    }

    public void logEnd(String userName) {
        logs.add("End:" + userName);
    }

    public List<String> getLogs() {
        return new ArrayList<>(logs);
    }

    public void exportToFile(String fileName) throws IOException {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (String logEntry : logs) {
                writer.write(logEntry + System.lineSeparator());
            }
        }
    }
}