package selenium.Day11;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsPractice {

    public void implicitWait() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://the-internet.herokuapp.com/dynamic_loading");

            driver.findElement(By.linkText("Example 2: Element rendered after the fact")).click();
            driver.findElement(By.xpath("//button[text()='Start']")).click();

            WebElement result = driver.findElement(By.id("finish"));
            System.out.println("Implicit wait result: " + result.getText());
        } finally {
            driver.quit();
        }
    }

    public void explicitWait() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/dynamic_loading");

            driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click();
            driver.findElement(By.xpath("//button[text()='Start']")).click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement result = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
            System.out.println("Explicit wait result: " + result.getText());
        } finally {
            driver.quit();
        }
    }

    public void fluentWait() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/login");

            FluentWait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(15))
                    .pollingEvery(Duration.ofMillis(500))
                    .ignoring(NoSuchElementException.class);

            WebElement username = wait.until(d -> {
                WebElement element = d.findElement(By.id("username"));
                return element.isDisplayed() ? element : null;
            });
            username.sendKeys("tomsmith");

            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            System.out.println("Fluent Wait login completed");
        } finally {
            driver.quit();
        }
    }

    public static void main(String[] args) {
        WaitsPractice practice = new WaitsPractice();
        practice.implicitWait();
        practice.explicitWait();
        practice.fluentWait();
    }
}
