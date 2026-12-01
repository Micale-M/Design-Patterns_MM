package Event_Logger;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class EventLogger {
    private static EventLogger uniqueInstance;
    private Map<String, List<String>> messages;
    private String outputDestination;

    private EventLogger() {
        messages = new HashMap<>();
        outputDestination = "Console";
    }

    public static synchronized EventLogger getInstance() {
        if (uniqueInstance == null) {
            System.out.println("Creating unique instance of Event Logger");
            uniqueInstance = new EventLogger();
        } else {
            System.out.println("Returning instance of Event Logger");
        }
        return uniqueInstance;
    }

    public void logMSG(String lvl, String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String entry = ("[" + timestamp + "] " + lvl + " - " + message);
        messages.computeIfAbsent(lvl, k -> new ArrayList<>()).add(entry);
        if(outputDestination.contains("console")){
            System.out.print(saveLogs());
        }
        if(outputDestination.contains("file")){
            try {
                    saveLogsFile("logs.txt");
                System.out.println("Logs saved to logs.txt.");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public Map<String, List<String>> getHistory() {
        return messages;
    }

    public void writeLogs() {
        for (String key : messages.keySet()) {
            System.out.println("Severity Level: " + key);
            for (String set : messages.get(key)) {
                System.out.println(set);
            }
        }
    }

    public void saveLogsFile(String filename) throws IOException {
        String logs = "";
        for (String key : messages.keySet()) {
            logs += ("Severity Level: " + key + "\n");
            for (String set : messages.get(key)) {
                logs += (set + "\n");
            }
        }
        FileWriter writer = new FileWriter(filename);
        writer.write(logs);
        writer.close();
    }

    public String saveLogs() {
        String logs = "";
        Object[] keySet = messages.keySet().toArray();
        for (int i = 0; i < keySet.length; i++) {
            if (i != keySet.length - 1) {
                logs += "Severity Level: " + keySet[i] + "\n" + messages.get(keySet[i]) + "\n";
            } else {
                logs += "Severity Level: " + keySet[i] + "\n" + messages.get(keySet[i]);
            }
        }
        return logs;
    }

    public void setOutputDestination(String destination){
        outputDestination = destination.toLowerCase();
    }

    public String getOutputDestination(){
        return outputDestination;
    }
}
