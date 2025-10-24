package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.JsonUtils;
import utils.ExcelUtils;
import utils.LoggerUtil;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class BaseTest {
	protected static WebDriver driver;
	protected static Properties config;
	protected static JsonUtils jsonUtils;
	protected static ExcelUtils excelUtils;
	protected static final Logger logger = LogManager.getLogger(BaseTest.class);

	@BeforeSuite
	public void setUp() {
		logger.info("Initializing test suite...");
		loadConfig();

		String browser = config.getProperty("browser", "chrome").toLowerCase();
		boolean remote = Boolean.parseBoolean(config.getProperty("remoteWebDriver", "false"));

		driver = initializeDriver(browser, remote);

		jsonUtils = new JsonUtils(config.getProperty("json_testdata_path"));
		excelUtils = new ExcelUtils(config.getProperty("excel_testdata_path"));

		logger.info("Test setup completed.");
	}

	private void loadConfig() {
		try {
			config = new Properties();
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + File.separator + "src"
					+ File.separator + "main" + File.separator + "resources" + File.separator + "config.properties");
			config.load(fis);
			fis.close();
			logger.info("Configuration file loaded successfully.");
		} catch (IOException e) {
			logger.error("Failed to load config.properties", e);
			throw new RuntimeException("Could not load config.properties");
		}
	}

	private WebDriver initializeDriver(String browser, boolean remote) {
		logger.info("Initializing WebDriver for browser: " + browser);
		WebDriver driver = null;

		try {
			if (browser.equals("chrome")) {
				WebDriverManager.chromedriver().setup();
				ChromeOptions options = new ChromeOptions();
				options.setAcceptInsecureCerts(true);
				if (remote) {
					driver = new RemoteWebDriver(new URL(config.getProperty("remote.url")), options);
				} else {

					driver = new ChromeDriver(options);
				}
			} else if (browser.equals("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				FirefoxOptions options = new FirefoxOptions();
				if (remote) {
					driver = new RemoteWebDriver(new URL(config.getProperty("remote.url")), options);
				} else {
					driver = new FirefoxDriver(options);
				}
			} else {
				throw new IllegalArgumentException("Unsupported browser: " + browser);
			}
			logger.info("WebDriver initialized successfully.");
		} catch (MalformedURLException e) {
			logger.error("Invalid remote URL for WebDriver", e);
			throw new RuntimeException(e);
		}
		return driver;
	}

	@AfterSuite
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			logger.info("WebDriver session terminated after test");
		}
	}
}