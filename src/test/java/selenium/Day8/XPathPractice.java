package selenium.Day8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathPractice {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/login");
            driver.manage().window().maximize();

            WebElement username = driver.findElement(By.xpath("//input[@id='username']"));
            username.sendKeys("tomsmith");

            driver.findElement(By.xpath("//input[@name='password']"))
                    .sendKeys("SuperSecretPassword!");
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

            System.out.println("Login result: "
                    + driver.findElement(By.id("flash")).getText().trim());
        } finally {
            driver.quit();
        }
    }
}
