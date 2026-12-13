package com.orangehrm.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties was not found");
            }
            PROPERTIES.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Could not load test configuration", e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        String override = System.getProperty(key);
        return override != null ? override : PROPERTIES.getProperty(key);
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
