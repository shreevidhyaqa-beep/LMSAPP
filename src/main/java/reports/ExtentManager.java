package reports;

import java.io.File;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
	private static final Logger log = LogManager.getLogger(ExtentManager.class);

    private static final String REPORT_PATH = System.getProperty("user.dir")+"/reports/extent-reports/ExtentReport.html";

    // Singleton instance
    private static ExtentReports extentReports;

    // One ExtentTest node per thread
    private static final ThreadLocal<ExtentTest> testThreadLocal = new ThreadLocal<>();

    private ExtentManager() {}
    
    public static synchronized ExtentReports getInstance() {
        if (extentReports == null) {
            extentReports = createInstance();
        }
        return extentReports;
    }
    private static ExtentReports createInstance() {
        // Create reports directory if it doesn't exist
        new File("reports/extent-reports/").mkdirs();
        
     // SparkReporter = generates the HTML file
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_PATH);
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("Hybrid Framework — Test Results");
        sparkReporter.config().setReportName("Automation Execution Report");
        sparkReporter.config().setEncoding("UTF-8");
        sparkReporter.config().setTimeStampFormat("dd-MMM-yyyy HH:mm:ss");

        ExtentReports reports = new ExtentReports();
        reports.attachReporter(sparkReporter);

        // System info shown in the report header
        reports.setSystemInfo("OS",           System.getProperty("os.name"));
        reports.setSystemInfo("Java",         System.getProperty("java.version"));
        reports.setSystemInfo("Environment",  "SauceDemo QA");
        reports.setSystemInfo("Framework",    "Selenium 4 + TestNG + Hybrid POM");
        reports.setSystemInfo("Tester",       System.getProperty("user.name"));

        log.info("ExtentReports created. Report path: {}", REPORT_PATH);
        return reports;
    }

    // ─────────────────────────────────────────────────────────────
    // Test Node Management
    // ─────────────────────────────────────────────────────────────

    /**
     * Creates a new test node in the report for the current thread.
     * Call this at the start of each test (in TestListener.onTestStart).
     */
    public static void createTest(String testName) {
        ExtentTest test = getInstance().createTest(testName);
        testThreadLocal.set(test);
        log.debug("Extent test node created: {}", testName);
    }

    /**
     * Returns the ExtentTest node for the current thread.
     * Call this to log steps: ExtentManager.getTest().pass("Login successful");
     */
    public static ExtentTest getTest() {
        return testThreadLocal.get();
    }

    /**
     * Removes the test node from ThreadLocal.
     * Call this at the end of each test to prevent memory leaks.
     */
    public static void removeTest() {
        testThreadLocal.remove();
    }

    // ─────────────────────────────────────────────────────────────
    // Flush — MUST be called in @AfterSuite
    // ─────────────────────────────────────────────────────────────

    /**
     * Writes all test results to the HTML file.
     * Without this call, the HTML file is empty / incomplete.
     */
    public static synchronized void flush() {
        if (extentReports != null) {
            extentReports.flush();
            log.info("ExtentReports flushed. Open: {}", REPORT_PATH);
        }
    }

}
