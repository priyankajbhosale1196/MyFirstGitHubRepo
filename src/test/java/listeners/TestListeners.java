package listeners;

import base.BaseTest;
import org.testng.ITestListener;
import org.testng.ITestResult;
import util.ScreenshotUtil;

public class TestListeners implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result){
        String testName=result.getName();
        ScreenshotUtil.captureScreenshot(BaseTest.driver,testName);
        System.out.println("Captured screenshot for failed testcase");
    }
}
