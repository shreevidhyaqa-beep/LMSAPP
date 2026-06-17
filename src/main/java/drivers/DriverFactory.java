package drivers;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class DriverFactory {
	 // ThreadLocal stores one driver PER THREAD
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    // Private constructor — no one should create a DriverFactory object
    private DriverFactory() {}
    public static void initDriver(String browser) {

        WebDriver driver;

        switch (browser.toLowerCase().trim()) {

            case "chrome":
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--disable-notifications");
                driver = new ChromeDriver(options);
                break;

            case "firefox":
               
                driver = new FirefoxDriver();
                driver.manage().window().maximize();
                break;

            case "edge":
               
                driver = new EdgeDriver();
                driver.manage().window().maximize();
                break;

            default:
                // If someone passes "safari" or typo, fail fast with clear message
                throw new IllegalArgumentException(
                    "Browser not supported: '" + browser + "'. Use: chrome, firefox, edge"
                );
               
        }
     // Set implicit wait — driver will wait up to 10s for elements
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Store driver for this thread
        driverThreadLocal.set(driver);
    }
    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }
        public static void quitDriver() {
            if (driverThreadLocal.get() != null) {
                driverThreadLocal.get().quit();
                driverThreadLocal.remove(); // prevents memory leak
            }
        }


}
