package util;

import com.google.common.io.Files;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    public static final String SCREENSHOTS_FOLDER = System.getProperty("user.dir") + "/screenshots/";

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        String timeStamp = new SimpleDateFormat("MMddyyyy_HHmmss").format(new Date());
        String filePath = SCREENSHOTS_FOLDER + screenshotName + "_" + timeStamp + ".png";

        if (!(driver instanceof TakesScreenshot)) {
            System.out.println("Skipping screenshot because WebDriver is not available");
            return filePath;
        }

        try {
            File screenshotsFolder = new File(SCREENSHOTS_FOLDER);
            if (!screenshotsFolder.exists()) {
                screenshotsFolder.mkdirs();
            }

            TakesScreenshot ts = (TakesScreenshot) driver;
            File sourceFile = ts.getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(filePath);
            Files.copy(sourceFile, destinationFile);
            System.out.println("Screenshot saved:: " + filePath);
        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }
        return filePath;
    }
}
