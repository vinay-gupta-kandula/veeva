package selenium.Day12;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandleTest {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/windows");

            String parentWindow = driver.getWindowHandle();
            driver.findElement(By.linkText("Click Here")).click();

            Set<String> windows = driver.getWindowHandles();
            for (String window : windows) {
                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    System.out.println("Child window title: " + driver.getTitle());
                    driver.close();
                    break;
                }
            }

            driver.switchTo().window(parentWindow);
            System.out.println("Parent window title: " + driver.getTitle());
        } finally {
            driver.quit();
        }
    }
}
