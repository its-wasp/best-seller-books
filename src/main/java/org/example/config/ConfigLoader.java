package org.example.config;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

/**
 * Loads configuration from a .properties file.
 * This makes the application more flexible by externalizing settings.
 */

public class ConfigLoader {
    private static final Properties properties = new Properties();

    static {
        try (FileReader reader = new FileReader("src/main/resources/config.properties")) {
            properties.load(reader);
        } catch (IOException e) {
            // In a real application, you'd use a robust logging framework here
            System.err.println("Error loading configuration file.");
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}