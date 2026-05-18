package Listners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

public class CustomListners implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test started: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test failed: " + result.getName());

        // Take screenshot on failure
        TakesScreenshot ts = (TakesScreenshot) BaseTest.driver;
        File fis = ts.getScreenshotAs(OutputType.FILE);
        File fout = new File("sample.png");

        try {
            FileUtils.copyFile(fis, fout);
            System.out.println("screenshot saved");
       
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test passed: " + result.getName());
    }
}
