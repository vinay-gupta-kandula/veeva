package selenium.Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextBoxAutomation {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://demoqa.com/text-box");

            driver.findElement(By.id("userName")).sendKeys("Vinay");
            driver.findElement(By.id("userEmail")).sendKeys("vinay@example.com");
            driver.findElement(By.id("currentAddress")).sendKeys("Training address");
            driver.findElement(By.id("permanentAddress")).sendKeys("Training address");
            driver.findElement(By.id("submit")).click();

            System.out.println("Submitted name: "
                    + driver.findElement(By.id("name")).getText());
        } finally {
            driver.quit();
        }
    }
}
