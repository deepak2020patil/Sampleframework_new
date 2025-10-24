package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static final Logger logger = LogManager.getLogger(ConfigReader.class);
	private static final Properties properties = new Properties();
	private static final String CONFIG_FILE_PATH = System.getProperty("user.dir") + File.separator + "src"
			+ File.separator + "main" + File.separator + "resources" + File.separator + "config.properties";

	static {
		try (FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH)) {
			properties.load(fileInputStream);
			logger.info("Config file loaded successfully.");
		} catch (IOException e) {
			logger.error("Error loading config.properties file: ", e);
		}
	}

	/**
	 * Fetches a property value by key from config.properties.
	 * 
	 * @param key Property key.
	 * @return Property value.
	 */
	public static String getProperty(String key) {
		String value = properties.getProperty(key);
		if (value == null || value.trim().isEmpty()) {
			logger.warn("Property key '" + key + "' is missing or empty in config.properties.");
		}
		return value;
	}
}
