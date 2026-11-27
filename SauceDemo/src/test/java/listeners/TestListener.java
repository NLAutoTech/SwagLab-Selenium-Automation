package listeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;


import base.BaseTest;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("TEST STARTED: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("TEST PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("TEST FAILED: " + result.getName());
        captureScreenshot(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("TEST SKIPPED: " + result.getName());
    }

    public void captureScreenshot(ITestResult result) {

        Object testClass = result.getInstance();

        if (testClass instanceof BaseTest) {

            WebDriver driver = ((BaseTest) testClass).driver;

            if (driver != null) {
                try {
                    File source = ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.FILE);

                    Path destination = Paths.get(
                            "screenshots",
                            result.getName() + "_" + System.currentTimeMillis() + ".png"
                    );

                    Files.createDirectories(destination.getParent());

                    Files.copy(source.toPath(), destination,
                            StandardCopyOption.REPLACE_EXISTING);

                    System.out.println("Screenshot saved at: "
                            + destination.toAbsolutePath());

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }


}
