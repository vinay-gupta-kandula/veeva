package selenium.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Methods {
    WebDriver driver;

    @BeforeMethod
    void open(){
       driver=new ChromeDriver();
       driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    void close(){
        driver.quit();
    }

    @Test
    void valid_login() throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
    }

    @Test(priority = 1)
    void invalid_login() throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sau");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
    }
}
