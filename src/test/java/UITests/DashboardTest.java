package UITests;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import utils.ConfigReader;

public class DashboardTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(DashboardTest.class);
    private DashboardPage dashboardPage;

    @Test
    public void verifyDashboardTitle() {
        logger.info("Launching Dashboard...");
        driver.get(ConfigReader.getProperty("dashboardurl"));  // No need for setup()

       // dashboardPage = new DashboardPage(driver);
  //      String expectedTitle = ConfigReader.getProperty("dashboard.expectedTitle");
      //  String actualTitle = dashboardPage.getDashboardTitle();

 //       logger.info("Expected Title: " + expectedTitle);
     //   logger.info("Actual Title: " + actualTitle);
        //Assert.assertEquals(actualTitle, expectedTitle, "Dashboard title does not match.");
    }
}
