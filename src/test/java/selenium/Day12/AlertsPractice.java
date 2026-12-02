package selenium.Day12;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsPractice {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/javascript_alerts");

            driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert text: " + alert.getText());
            alert.accept();

            driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
            Alert confirm = driver.switchTo().alert();
            System.out.println("Confirm text: " + confirm.getText());
            confirm.dismiss();

            driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
            Alert prompt = driver.switchTo().alert();
            prompt.sendKeys("Vinay");
            prompt.accept();
            System.out.println("Prompt result: " + driver.findElement(By.id("result")).getText());
        } finally {
            driver.quit();
        }
    }
}

