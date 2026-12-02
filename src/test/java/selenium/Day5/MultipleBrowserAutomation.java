package selenium.Day5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.ArrayList;
import java.util.List;

public class MultipleBrowserAutomation {

    public static void main(String[] args) {
        List<WebDriver> drivers = new ArrayList<>();
        try {
            openPage(new ChromeDriver(), drivers);
            openPage(new EdgeDriver(), drivers);
            openPage(new FirefoxDriver(), drivers);
        } finally {
            for (WebDriver driver : drivers) {
                driver.quit();
            }
        }
    }

    private static void openPage(WebDriver driver, List<WebDriver> drivers) {
        drivers.add(driver);
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");
        System.out.println(driver.getClass().getSimpleName() + ": " + driver.getTitle());
    }
}

