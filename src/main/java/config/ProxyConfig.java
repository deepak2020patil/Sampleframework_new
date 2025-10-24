package config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import base.BaseTest;
import utils.LoggerUtil;
import java.util.Properties;

public class ProxyConfig {
    protected static final Logger logger = LogManager.getLogger(ProxyConfig.class);
    private Proxy proxy;

    public ProxyConfig(Properties config) {
        configureProxy(config);
    }

    private void configureProxy(Properties config) {
        try {
            boolean isProxyEnabled = Boolean.parseBoolean(config.getProperty("proxy.enabled", "false"));
            if (isProxyEnabled) {
                String proxyHost = config.getProperty("proxy.host");
                String proxyPort = config.getProperty("proxy.port");

                if (proxyHost == null || proxyPort == null) {
                    logger.warn("Proxy settings are enabled but missing required values in config.properties");
                    return;
                }

                String proxyAddress = proxyHost + ":" + proxyPort;
                proxy = new Proxy();
                proxy.setHttpProxy(proxyAddress);
                proxy.setSslProxy(proxyAddress);
                logger.info("Proxy configured: " + proxyAddress);
            } else {
                logger.info("Proxy is disabled.");
            }
        } catch (Exception e) {
            logger.error("Error configuring proxy settings", e);
        }
    }

    public void applyProxySettings(ChromeOptions options) {
        try {
            if (proxy != null) {
                options.setProxy(proxy);
                logger.info("Proxy applied to ChromeOptions.");
            }
        } catch (Exception e) {
            logger.error("Error applying proxy to ChromeOptions", e);
        }
    }

    public void applyProxySettings(FirefoxOptions options) {
        try {
            if (proxy != null) {
                options.setProxy(proxy);
                logger.info("Proxy applied to FirefoxOptions.");
            }
        } catch (Exception e) {
            logger.error("Error applying proxy to FirefoxOptions", e);
        }
    }

    public Proxy getProxy() {
        return proxy;
    }
}
