package listners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

import drivers.DriverFactory;
import reports.ExtentManager;
import utilities.ScreenshotUtils;

public class TestListner implements ITestListener {
	private static final Logger log = LogManager.getLogger(TestListner.class);

    // ── Suite Level ──────────────────────────────────────────────────

    @Override
    public void onStart(ITestContext context) {
        log.info("======================================================");
        log.info("SUITE STARTED: {}", context.getName());
        log.info("======================================================");
        // Initialise ExtentReports before any test runs
        ExtentManager.getInstance();
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("======================================================");
        log.info("SUITE FINISHED: {} | Pass={} Fail={} Skip={}",
            context.getName(),
            context.getPassedTests().size(),
            context.getFailedTests().size(),
            context.getSkippedTests().size()
        );
        log.info("======================================================");

        // CRITICAL: write the HTML file to disk
        ExtentManager.flush();
    }

    // ── Test Level ───────────────────────────────────────────────────

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.info("---------- TEST STARTED: {} ----------", testName);

        // Create a node in the HTML report for this test
        ExtentManager.createTest(testName);
        ExtentManager.getTest().log(Status.INFO, "Test Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.info("PASS ✓  {}", testName);

        ExtentManager.getTest().log(Status.PASS, "Test Passed");
        ExtentManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName  = result.getMethod().getMethodName();
        String errorMsg  = result.getThrowable().getMessage();

        log.error("FAIL ✗  {} | {}", testName, errorMsg);

        // 1. Log the failure reason
        ExtentManager.getTest().log(
            Status.FAIL,
            "Test Failed: " + errorMsg
        );

        // 2. Capture screenshot and embed in report
        String screenshotPath = ScreenshotUtils.captureScreenshot(
            DriverFactory.getDriver(), testName
        );

        if (screenshotPath != null && ExtentManager.getTest() != null) {
            try {
                ExtentManager.getTest()
                    .addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
                log.info("Screenshot attached to report: {}", screenshotPath);
            } catch (Exception e) {
                log.error("Could not attach screenshot to report: {}", e.getMessage());
            }
        }

        ExtentManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.warn("SKIP ➔  {}", testName);

        ExtentManager.getTest().log(Status.SKIP, "Test Skipped");
        ExtentManager.removeTest();
    }

}
