package selenium.Day13;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScreenshotCapture {

    public static void main(String[] args) throws Exception {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/");
            Thread.sleep(3000);

            TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
            File source = screenshotDriver.getScreenshotAs(OutputType.FILE);
            File destination = new File("screenshots/the-internet.png");

            Files.createDirectories(destination.toPath().getParent());
            Files.copy(source.toPath(), destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot captured successfully: "
                    + destination.getAbsolutePath());
        } finally {
            driver.quit();
        }
    }
}
