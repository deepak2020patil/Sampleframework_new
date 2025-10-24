package utils;

import java.io.File;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.qameta.allure.internal.shadowed.jackson.databind.JsonNode;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;
import utils.LoggerUtil;

public class JsonUtils {
	protected static final Logger logger = LogManager.getLogger(JsonUtils.class);
    private JsonNode jsonNode;
    private final String filePath;

    public JsonUtils(String jsonFilePath) {
        this.filePath = System.getProperty("user.dir") + File.separator + jsonFilePath;
        loadJson();
    }

    private void loadJson() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            File file = new File(filePath);
            if (!file.exists()) {
                throw new IOException("JSON file not found: " + filePath);
            }
            jsonNode = objectMapper.readTree(file);
            logger.info("Successfully loaded JSON file: " + filePath);
        } catch (IOException e) {
            logger.error("Error loading JSON file: " + filePath, e);
            throw new RuntimeException("Failed to load JSON file: " + filePath, e);
        }
    }

    public String getString(String key) {
        try {
            if (jsonNode.has(key)) {
                return jsonNode.get(key).asText();
            } else {
                logger.warn("Key not found in JSON: " + key);
                return null;
            }
        } catch (Exception e) {
            logger.error("Error retrieving key from JSON: " + key, e);
            return null;
        }
    }

    public int getInt(String key) {
        try {
            if (jsonNode.has(key)) {
                return jsonNode.get(key).asInt();
            } else {
                logger.warn("Key not found in JSON: " + key);
                return -1;
            }
        } catch (Exception e) {
            logger.error("Error retrieving integer value from JSON: " + key, e);
            return -1;
        }
    }

    public boolean getBoolean(String key) {
        try {
            if (jsonNode.has(key)) {
                return jsonNode.get(key).asBoolean();
            } else {
                logger.warn("Key not found in JSON: " + key);
                return false;
            }
        } catch (Exception e) {
            logger.error("Error retrieving boolean value from JSON: " + key, e);
            return false;
        }
    }
}
