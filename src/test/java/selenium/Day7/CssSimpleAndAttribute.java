package selenium.Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSimpleAndAttribute {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/login");

            WebElement username = driver.findElement(By.cssSelector("#username"));
            username.sendKeys("tomsmith");
            driver.findElement(By.cssSelector("input[name='password']"))
                    .sendKeys("SuperSecretPassword!");
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            System.out.println("Login result: "
                    + driver.findElement(By.id("flash")).getText().trim());
        } finally {
            driver.quit();
        }
    }
}
