package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import drivers.DriverFactory;
import reports.ExtentManager;
import utilities.ConfigReader;

public class BaseTest {
	private static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeSuite(alwaysRun = true)
    public void suiteSetUp() {
        log.info("========== SUITE SETUP: Initialising ExtentReports ==========");
        ExtentManager.getInstance();
    }
	@BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigReader.getProperty("browser");
        String url     = ConfigReader.getProperty("url");
        log.info(">>> Setting up | browser={} | url={}", browser, url);
        System.out.println(">>> Setting up: browser=" + browser + " | url=" + url);
        DriverFactory.initDriver(browser);
        getDriver().get(url);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
    	log.info(">>> Tearing down | closing browser");
        System.out.println(">>> Tearing down: closing browser");
        DriverFactory.quitDriver();
    }
    @AfterSuite(alwaysRun = true)
    public void suiteTearDown() {
        log.info("========== SUITE TEARDOWN: Flushing ExtentReports ==========");
        ExtentManager.flush();
    }

    protected WebDriver getDriver() {
        return DriverFactory.getDriver();
    }
}
