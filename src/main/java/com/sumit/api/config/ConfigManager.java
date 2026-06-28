package com.sumit.api.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads and exposes environment-specific configuration.
 * Environment is selected via -Denv=qa|dev|staging|prod (defaults to qa).
 * Resolution order: System property > config/{env}.properties > config/config.properties (fallback)
 */
public final class ConfigManager {

    private static final Logger log = LogManager.getLogger(ConfigManager.class);
    private static final Properties properties = new Properties();
    private static final String DEFAULT_ENV = "qa";
    private static String activeEnv;

    static {
        loadProperties();
    }

    private ConfigManager() {
        // utility class
    }

    private static void loadProperties() {
        activeEnv = System.getProperty("env", DEFAULT_ENV).toLowerCase();
        String fileName = "config/" + activeEnv + ".properties";

        try (InputStream is = ConfigManager.class.getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) {
                log.warn("Config file '{}' not found on classpath, falling back to config/config.properties", fileName);
                loadFallback();
                return;
            }
            properties.load(is);
            log.info("Loaded configuration for environment: '{}'", activeEnv);
        } catch (IOException e) {
            log.error("Failed to load configuration file: {}", fileName, e);
            throw new RuntimeException("Could not load environment config: " + fileName, e);
        }
    }

    private static void loadFallback() {
        try (InputStream is = ConfigManager.class.getClassLoader().getResourceAsStream("config/config.properties")) {
            if (is == null) {
                throw new RuntimeException("No config.properties fallback found on classpath either.");
            }
            properties.load(is);
            log.info("Loaded fallback configuration (config.properties)");
        } catch (IOException e) {
            throw new RuntimeException("Could not load fallback config.properties", e);
        }
    }

    /**
     * Fetches a property value. Checks JVM system property first (so -Dkey=value
     * always overrides file-based config), then the environment properties file.
     */
    public static String get(String key) {
        String systemOverride = System.getProperty(key);
        if (systemOverride != null && !systemOverride.isBlank()) {
            return systemOverride;
        }
        String value = properties.getProperty(key);
        if (value == null) {
            log.warn("Configuration key '{}' not found for environment '{}'", key, activeEnv);
        }
        return value;
    }

    public static String get(String key, String defaultValue) {
        String value = get(key);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }

    public static int getInt(String key, int defaultValue) {
        String value = get(key);
        try {
            return value == null ? defaultValue : Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            log.warn("Could not parse '{}' as int for key '{}', using default {}", value, key, defaultValue);
            return defaultValue;
        }
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key);
        return value == null ? defaultValue : Boolean.parseBoolean(value.trim());
    }

    public static String baseUri() {
        return get("base.uri");
    }

    public static int requestTimeout() {
        return getInt("request.timeout.ms", 30000);
    }

    public static String activeEnvironment() {
        return activeEnv;
    }
}
