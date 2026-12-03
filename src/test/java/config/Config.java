package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream stream = Config.class.getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (stream == null) {
                throw new IllegalStateException("config.properties not found");
            }

            PROPERTIES.load(stream);
        } catch (IOException error) {
            throw new IllegalStateException("Cannot read config.properties", error);
        }
    }

    private Config() {
    }

    public static String baseUrl() {
        return PROPERTIES.getProperty("baseUrl", "http://localhost:8000");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(PROPERTIES.getProperty("headless", "true"));
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }
}
