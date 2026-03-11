package config;

public class ConfigManager {
    private static ConfigManager instance;
    private final ConfigReader configReader;

    private ConfigManager() {
        configReader = new ConfigReader();
    }

    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    public String getBrowser() {
        return configReader.getProperty("browser");
    }

    public String getAppUrl() {
        return configReader.getProperty("url");
    }

    public int getImplicitWait() {
        return Integer.parseInt(configReader.getProperty("implicitWait"));
    }

    public int getPageLoadTimeout() {
        return Integer.parseInt(configReader.getProperty("pageLoadTimeout"));
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(configReader.getProperty("headless"));
    }
}
