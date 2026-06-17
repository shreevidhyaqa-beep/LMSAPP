package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
	private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);

    private static final String SCREENSHOT_DIR = ConfigReader.getProperty("screenshot.path");
    private static final String TIMESTAMP_FMT  = "yyyyMMdd_HHmmss";
    
    private ScreenshotUtils() {};
    
    public static String captureScreenshot(WebDriver driver, String testName) {

        // Guard: don't crash if driver was already quit
        if (driver == null) {
            log.warn("Screenshot skipped — driver is null. Test: {}", testName);
            return null;
        }
        // Build file name: TestName_20240115_143022.png
        String timestamp = new SimpleDateFormat(TIMESTAMP_FMT).format(new Date());
        String fileName  = testName + "_" + timestamp + ".png";
        String filePath  = SCREENSHOT_DIR + fileName;

        try {
            // Ensure directory exists (creates all parent dirs if needed)
            File directory = new File(SCREENSHOT_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
                log.info("Created screenshot directory: {}", SCREENSHOT_DIR);
            }

            // Selenium captures screenshot as a temp file
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Copy to our reports folder
            File destFile = new File(filePath);
            FileUtils.copyFile(srcFile, destFile);

            log.info("Screenshot saved: {}", destFile.getAbsolutePath());
            return destFile.getAbsolutePath();

        } catch (IOException e) {
            log.error("Failed to save screenshot for '{}': {}", testName, e.getMessage());
            return null;
        }
    }
    
}
