package selenium.Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorPractice {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/login");
            driver.manage().window().maximize();

            WebElement username = driver.findElement(By.cssSelector("input#username"));
            username.sendKeys("tomsmith");

            driver.findElement(By.cssSelector("input[name='password']"))
                    .sendKeys("SuperSecretPassword!");
            driver.findElement(By.cssSelector("button.radius[type='submit']")).click();

            System.out.println("Page heading: " + driver.findElement(By.cssSelector("h2")).getText());
        } finally {
            driver.quit();
        }
    }
}
