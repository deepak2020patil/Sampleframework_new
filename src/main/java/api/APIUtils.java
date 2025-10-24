package api;

import static io.restassured.RestAssured.given;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.ConfigReader;

public class APIUtils {
    private static final Logger logger = LogManager.getLogger(APIUtils.class);
    private static final String BASE_URL = ConfigReader.getProperty("base_url"); // Read from config.properties

    /**
     * Creates a RequestSpecification with optional authentication and headers.
     * @param username API username.
     * @param encryptedPassword Encrypted password.
     * @param headers Optional headers.
     * @return Configured RequestSpecification.
     */
    private static RequestSpecification createRequest(String username, String encryptedPassword, Map<String, String> headers) {
        RequestSpecification request = given().baseUri(BASE_URL);
        
        // Set Basic Auth if username and password are provided
        if (username != null && encryptedPassword != null) {
            String authHeader = AuthUtils.getBasicAuthHeader(username, encryptedPassword);
            if (authHeader != null) {
                request.header("Authorization", authHeader);
            } else {
                logger.error("Failed to set Basic Auth header.");
            }
        }

        // Add headers if provided
        if (headers != null) {
            request.headers(headers);
        }

        return request;
    }

    /**
     * Sends a GET request.
     * @param endpoint API endpoint.
     * @param username API username (Optional).
     * @param encryptedPassword Encrypted password (Optional).
     * @param headers Optional headers.
     * @return Response object.
     */
    public static Response sendGetRequest(String endpoint, String username, String encryptedPassword, Map<String, String> headers) {
        try {
            logger.info("Sending GET request to: " + BASE_URL + endpoint);
            Response response = createRequest(username, encryptedPassword, headers).when().get(endpoint);
            logger.info("Response: " + response.getStatusCode() + " - " + response.getBody().asString());
            return response;
        } catch (Exception e) {
            logger.error("Error in GET request: ", e);
            return null;
        }
    }

    /**
     * Sends a POST request.
     * @param endpoint API endpoint.
     * @param username API username (Optional).
     * @param encryptedPassword Encrypted password (Optional).
     * @param body Request body as JSON string.
     * @param headers Optional headers.
     * @return Response object.
     */
    public static Response sendPostRequest(String endpoint, String username, String encryptedPassword, String body, Map<String, String> headers) {
        try {
            logger.info("Sending POST request to: " + BASE_URL + endpoint);
            Response response = createRequest(username, encryptedPassword, headers).body(body).when().post(endpoint);
            logger.info("Response: " + response.getStatusCode() + " - " + response.getBody().asString());
            return response;
        } catch (Exception e) {
            logger.error("Error in POST request: ", e);
            return null;
        }
    }

    /**
     * Sends a PUT request.
     * @param endpoint API endpoint.
     * @param username API username (Optional).
     * @param encryptedPassword Encrypted password (Optional).
     * @param body Request body as JSON string.
     * @param headers Optional headers.
     * @return Response object.
     */
    public static Response sendPutRequest(String endpoint, String username, String encryptedPassword, String body, Map<String, String> headers) {
        try {
            logger.info("Sending PUT request to: " + BASE_URL + endpoint);
            Response response = createRequest(username, encryptedPassword, headers).body(body).when().put(endpoint);
            logger.info("Response: " + response.getStatusCode() + " - " + response.getBody().asString());
            return response;
        } catch (Exception e) {
            logger.error("Error in PUT request: ", e);
            return null;
        }
    }

    /**
     * Sends a DELETE request.
     * @param endpoint API endpoint.
     * @param username API username (Optional).
     * @param encryptedPassword Encrypted password (Optional).
     * @param headers Optional headers.
     * @return Response object.
     */
    public static Response sendDeleteRequest(String endpoint, String username, String encryptedPassword, Map<String, String> headers) {
        try {
            logger.info("Sending DELETE request to: " + BASE_URL + endpoint);
            Response response = createRequest(username, encryptedPassword, headers).when().delete(endpoint);
            logger.info("Response: " + response.getStatusCode() + " - " + response.getBody().asString());
            return response;
        } catch (Exception e) {
            logger.error("Error in DELETE request: ", e);
            return null;
        }
    }
}
