package utilities;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	 private static final Logger log = LogManager.getLogger(WaitUtils.class);
	
	 private static final int DEFAULT_TIMEOUT = getDefaultTimeout();
	 private WaitUtils() {}

	 
	 
	    private static int getDefaultTimeout() {
	        try {
	            return ConfigReader.getInt("explicit.wait");
	        } catch (Exception e) {
	            return 15;
	        }
	    }
	    
	    public static WebElement waitForVisibility(WebDriver driver, By locator) {
	        log.debug("Waiting for visibility: {}", locator);
	        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
	            .until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    public static WebElement waitForVisibility(WebDriver driver, By locator, int timeoutSec) {
	        log.debug("Waiting for visibility ({}s): {}", timeoutSec, locator);
	        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSec))
	            .until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    public static WebElement waitForVisibility(WebDriver driver, WebElement element) {
	        log.debug("Waiting for visibility of WebElement");
	        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
	            .until(ExpectedConditions.visibilityOf(element));
	    }

	    // ─────────────────────────────────────────────────────────────
	    // Wait for Element Clickable
	    // ─────────────────────────────────────────────────────────────

	    /**
	     * Waits until the element is both visible AND enabled (clickable).
	     * Use before clicking buttons, links, checkboxes.
	     */
	    public static WebElement waitForClickability(WebDriver driver, By locator) {
	        log.debug("Waiting for clickability: {}", locator);
	        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
	            .until(ExpectedConditions.elementToBeClickable(locator));
	    }

	    public static WebElement waitForClickability(WebDriver driver, WebElement element) {
	        log.debug("Waiting for clickability of WebElement");
	        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
	            .until(ExpectedConditions.elementToBeClickable(element));
	    }

	    // ─────────────────────────────────────────────────────────────
	    // Wait for URL
	    // ─────────────────────────────────────────────────────────────

	    /**
	     * Waits until the current URL contains the given substring.
	     * Useful after clicking navigation links.
	     */
	    public static void waitForUrlContains(WebDriver driver, String urlFragment) {
	        log.debug("Waiting for URL to contain: {}", urlFragment);
	        new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
	            .until(ExpectedConditions.urlContains(urlFragment));
	    }

	    // ─────────────────────────────────────────────────────────────
	    // Wait for Element Invisible
	    // ─────────────────────────────────────────────────────────────

	    /**
	     * Waits until the loading spinner or overlay disappears.
	     */
	    public static void waitForInvisibility(WebDriver driver, By locator) {
	        log.debug("Waiting for invisibility: {}", locator);
	        new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
	            .until(ExpectedConditions.invisibilityOfElementLocated(locator));
	    }
}
