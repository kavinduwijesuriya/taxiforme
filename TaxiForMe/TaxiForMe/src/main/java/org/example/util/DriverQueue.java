package org.example.util;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.logging.Logger;

public class DriverQueue {
    private static final Logger LOGGER = Logger.getLogger(DriverQueue.class.getName());
    private static DriverQueue instance;
    private Queue<String> queue = new LinkedList<>();

    private DriverQueue() {
        try {
            for (String line : FileUtil.readAll("driver.txt")) {
                String[] parts = line.split("\\|");
                if (parts.length > 0) {
                    String driverId = parts[0];
                    queue.add(driverId);
                    LOGGER.info("Added driver ID to queue: " + driverId);
                } else {
                    LOGGER.warning("Invalid line in driver.txt: " + line);
                }
            }
            LOGGER.info("Driver queue initialized with " + queue.size() + " drivers");
        } catch (IOException e) {
            LOGGER.severe("Failed to initialize driver queue: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static synchronized DriverQueue getInstance() {
        if (instance == null) {
            instance = new DriverQueue();
        }
        return instance;
    }

    public synchronized String assignNextDriver() {
        String driverId = queue.poll();
        if (driverId == null) {
            LOGGER.warning("No drivers available in queue");
        } else {
            LOGGER.info("Assigned driver ID: " + driverId);
        }
        return driverId;
    }

    public synchronized void returnDriver(String driverId) {
        if (driverId != null) {
            queue.offer(driverId);
            LOGGER.info("Returned driver ID to queue: " + driverId);
        }
    }

    public synchronized void removeDriver(String driverId) {
        if (queue.remove(driverId)) {
            LOGGER.info("Removed driver ID from queue: " + driverId);
        } else {
            LOGGER.warning("Driver ID not found in queue: " + driverId);
        }
    }
}