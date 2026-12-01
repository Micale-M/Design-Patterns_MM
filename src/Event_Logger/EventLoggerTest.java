package Event_Logger;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class EventLoggerTest {

    @org.junit.jupiter.api.Test
    void getInstance() {
        EventLogger logger1 = EventLogger.getInstance();
        EventLogger logger2 = EventLogger.getInstance();
        assertSame(logger1, logger2);
    }

    @org.junit.jupiter.api.Test
    void logMSG() {
        EventLogger logger = EventLogger.getInstance();
        logger.logMSG("DEBUG", "Fix the code.");
        String lastMessage = logger.getHistory().get("DEBUG").getLast();
        assertTrue(lastMessage.contains("Fix the code."));
    }

    @org.junit.jupiter.api.Test
    void getHistory() {
        EventLogger logger = EventLogger.getInstance();
        int before = logger.getHistory().size();
        logger.logMSG("INFO", "Message1");
        int after = logger.getHistory().size();
        assertEquals(before + 1, after);
    }

    @org.junit.jupiter.api.Test
    void saveLogsFile() {
        EventLogger logger = EventLogger.getInstance();
        logger.logMSG("INFO", "Test");
        String filename = "testLogs.txt";
        try {
            logger.saveLogsFile(filename);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        File file = new File(filename);
        assertTrue(file.exists());
        assertTrue(file.length() > 0);
        file.delete();
    }

    @org.junit.jupiter.api.Test
    void setOutputDestination() {
        EventLogger logger = EventLogger.getInstance();
        logger.setOutputDestination("File");
        assertEquals("file", logger.getOutputDestination());
    }
}