package selenium.Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/");
            Thread.sleep(3000);
            driver.findElement(By.linkText("Dropdown")).click();
            Thread.sleep(3000);

            Select course = new Select(driver.findElement(By.id("dropdown")));
            course.selectByVisibleText("Option 1");
            course.selectByValue("1");
            course.selectByIndex(2);
        } finally {
            driver.quit();
        }
    }
}
