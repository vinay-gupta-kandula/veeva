package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class OwlCodePage {
    WebDriver driver;

    public OwlCodePage(WebDriver driver) {
        this.driver = driver;

    }

    By OwlCode = By.linkText("Owl Code");
    By Practice = By.linkText("Practice");
    By username = By.name("roll_no");
    By password = By.name("password");
    By loginButton = By.xpath("//a[normalize-space()='Login']");
    By signin = By.xpath("//button[normalize-space()='Sign in']");
    By selectcourse=By.xpath("/html/body/div[1]/div/div[5]/div/div/div/div[8]/div/div/div/button");

    public void login() throws InterruptedException {
        driver.findElement(loginButton).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,200);");
        Thread.sleep(2000);
    }

    public void username(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void pass(String password1) {
        driver.findElement(password).sendKeys(password1);
    }

    public void siginclick() throws InterruptedException {
        driver.findElement(signin).click();
        Thread.sleep(2000);
    }

    public void owlcodeclick() throws InterruptedException {
        driver.findElement(OwlCode).click();
        Thread.sleep(2000);
    }

    public void practiceclick() throws InterruptedException {
        driver.findElement(Practice).click();
        JavascriptExecutor js1=(JavascriptExecutor) driver;
        js1.executeScript("window.scrollBy(0,200)");

        Thread.sleep(2000);
    }
    public void course() throws InterruptedException {
        driver.findElement(selectcourse).click();
        Thread.sleep(2000);
    }


}









