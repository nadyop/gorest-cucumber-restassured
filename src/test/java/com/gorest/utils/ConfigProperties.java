package com.gorest.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigProperties {
    private static Properties properties;
    private static final String CONFIG_FILE = "config.properties";
    
    static {
        loadProperties();
    }
    
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream inputStream = ConfigProperties.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {
            if (inputStream != null) {
                properties.load(inputStream);
            } else {
                throw new RuntimeException("Configuration file '" + CONFIG_FILE + "' not found in classpath");
            }
        } catch (IOException e) {
            throw new RuntimeException("Error loading configuration file: " + e.getMessage(), e);
        }
    }
    
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Property '" + key + "' not found or empty in configuration file");
        }
        return value.trim();
    }
    
    public static String getApiToken() {
        return getProperty("gorest.api.token");
    }
    
    public static String getBaseUrl() {
        return getProperty("gorest.api.baseurl");
    }
}
