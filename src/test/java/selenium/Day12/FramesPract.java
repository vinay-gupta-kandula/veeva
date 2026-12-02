package selenium.Day12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesPract {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/nested_frames");

            driver.switchTo().frame("frame-top");
            driver.switchTo().frame("frame-left");
            System.out.println("Left frame text: "
                    + driver.findElement(By.tagName("body")).getText());

            driver.switchTo().parentFrame();
            driver.switchTo().frame("frame-middle");
            System.out.println("Middle frame text: "
                    + driver.findElement(By.id("content")).getText());

            driver.switchTo().defaultContent();
        } finally {
            driver.quit();
        }
    }
}

