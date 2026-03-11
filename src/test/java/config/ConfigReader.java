package config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private Properties properties;

    public ConfigReader() {
        properties = new Properties();
        try (FileInputStream fileInputStream = new FileInputStream("src/test/resources/config.properties")) {
            properties.load(fileInputStream);
        } catch (IOException e) {
            logger.error("Failed to load config.properties file: " + e.getMessage());
            throw new RuntimeException("Configuration file not found!");
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
