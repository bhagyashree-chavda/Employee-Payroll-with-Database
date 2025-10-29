package org.example.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties not found in the resources folder");
            }
            prop.load(input);
        } catch (IOException e) {
            throw new RuntimeException("failed to load the configuration ");

        }

    }

    public static String getProperty(String key) {
        return prop.getProperty(key);

    }
}
