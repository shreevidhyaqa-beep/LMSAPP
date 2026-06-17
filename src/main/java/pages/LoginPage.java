package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtils;

public class LoginPage {
	private static final Logger log = LogManager.getLogger(LoginPage.class);
	 private WebDriver driver;

	    // ── Locators using @FindBy ──────────────────────────────────────
	    // PageFactory maps these to actual browser elements

	    @FindBy(id = "user-name")
	    private WebElement usernameField;

	    @FindBy(id = "password")
	    private WebElement passwordField;

	    @FindBy(id = "login-button")
	    private WebElement loginButton;

	    @FindBy(css = "[data-test='error']")
	    private WebElement errorMessageContainer;
   
	    @FindBy(css = ".login_logo")
	    private WebElement loginLogo;

	    // ── Constructor ─────────────────────────────────────────────────
	    // PageFactory.initElements() MUST be called here
	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // ── Action Methods ───────────────────────────────────────────────

//	    public void enterUsername(String username) {
//	    	 log.info("Entering username: {}", username);
//	        usernameField.clear();
//	        usernameField.sendKeys(username);
//	    }
//
//	    public void enterPassword(String password) {
//	    	log.info("Entering password");
//	        passwordField.clear();
//	        passwordField.sendKeys(password);
//	    }
//
//	    public void clickLogin() {
//	    	 log.info("Clicking login button");
//	        loginButton.click();
//	    }
//
//	    /**
//	     * Shortcut: enter both fields and click login in one call.
//	     * Tests use this 90% of the time.
//	     */
//	    public void login(String username, String password) {
//	    	log.info("Logging in as: {}", username);
//	        enterUsername(username);
//	        enterPassword(password);
//	        clickLogin();
//	        log.debug("Login button clicked successfully");
//	    }
//	    public boolean isLoginPageDisplayed() {
//	        try {
//	            return loginLogo.isDisplayed();
//	        } catch (Exception e) {
//	            return false;
//	        }
//	    }
//
//	    public boolean isErrorDisplayed() {
//	        try {
//	            return errorMessageContainer.isDisplayed();
//	        } catch (Exception e) {
//	        	 log.error("Unable to locate error message container", e);
//	            return false;
//	        }
//	    }
//	    
//	    public String getErrorMessage() {
//	    		String errorMsg=errorMessageContainer.getText();
//	    		log.info("Error message: {}", errorMsg);
//	        return errorMsg;
//	    }
//	    
	    
	    // ── Action Methods (with waits and logging) ──────────────────────

	    public void enterUsername(String username) {
	        log.info("Entering username: {}", username);
	        WaitUtils.waitForVisibility(driver, usernameField);
	        usernameField.clear();
	        usernameField.sendKeys(username);
	    }

	    public void enterPassword(String password) {
	        log.info("Entering password");
	        WaitUtils.waitForVisibility(driver, passwordField);
	        passwordField.clear();
	        passwordField.sendKeys(password);
	    }

	    public void clickLogin() {
	        log.info("Clicking login button");
	        WaitUtils.waitForClickability(driver, loginButton);
	        loginButton.click();
	    }

	    public void login(String username, String password) {
	        log.info("Logging in as: {}", username);
	        enterUsername(username);
	        enterPassword(password);
	        clickLogin();
	    }

	    // ── Verification Methods ─────────────────────────────────────────

	    public boolean isLoginPageDisplayed() {
	        try {
	            WaitUtils.waitForVisibility(driver, loginLogo);
	            log.info("Login page is displayed");
	            return true;
	        } catch (Exception e) {
	            log.warn("Login page not displayed: {}", e.getMessage());
	            return false;
	        }
	    }

	    public boolean isErrorDisplayed() {
	        try {
	            WaitUtils.waitForVisibility(driver, errorMessageContainer);
	            return errorMessageContainer.isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public String getErrorMessage() {
	        WaitUtils.waitForVisibility(driver,
	            By.cssSelector("[data-test='error']"));
	        String msg = errorMessageContainer.getText();
	        log.info("Error message: {}", msg);
	        return msg;
	    }
}
