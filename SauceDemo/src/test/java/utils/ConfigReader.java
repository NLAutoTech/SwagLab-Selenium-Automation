package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	 private static final String FILE = "src/test/resources/config.properties";
	    private static final Properties props = new Properties();

	    static {
	        try (FileInputStream fis = new FileInputStream(FILE)) {
	            props.load(fis);
	        } catch (IOException e) {
	            throw new RuntimeException("Could not read config file: " + FILE, e);
	        }
	    }

	    public static String get(String key) {
	        String value = props.getProperty(key);
	        if (value == null) {
	            throw new RuntimeException("Key not found in config file: " + key);
	        }
	        return value.trim();
	    }
}
