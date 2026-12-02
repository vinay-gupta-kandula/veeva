package selenium.Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagLocatorPractice {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/");

            WebElement heading = driver.findElement(By.tagName("h1"));
            System.out.println("Page heading: " + heading.getText());
            System.out.println("Link count: " + driver.findElements(By.tagName("a")).size());
        } finally {
            driver.quit();
        }
    }
}
