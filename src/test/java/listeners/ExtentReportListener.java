package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.cucumber.testng.PickleWrapper;

import org.testng.ITestListener;
import org.testng.IExecutionListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExtentReportListener implements ITestListener, IExecutionListener {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onExecutionStart() {
        try {
            Files.createDirectories(Path.of("test-output/ExtentReport"));

            ExtentSparkReporter spark =
                    new ExtentSparkReporter("test-output/ExtentReport/ExtentSpark.html");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "REST Assured API Automation");
            extent.setSystemInfo("Framework", "TestNG + Cucumber BDD");
            extent.setSystemInfo("Language", "Java 21");

        } catch (IOException e) {
            throw new RuntimeException("Unable to initialize Extent Report", e);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        // Capture the actual Cucumber scenario name
        for (Object parameter : result.getParameters()) {
            if (parameter instanceof PickleWrapper) {
                testName = ((PickleWrapper) parameter).getPickle().getName();
                break;
            }
        }

        ExtentTest extentTest = extent.createTest(testName);
        extentTest.assignCategory(result.getTestClass().getName());

        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test Failed");
        if (result.getThrowable() != null) {
            test.get().fail(result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test Skipped");
        if (result.getThrowable() != null) {
            test.get().skip(result.getThrowable());
        }
    }

    @Override
    public void onExecutionFinish() {
        if (extent != null) {
            extent.flush();
        }
    }
}
