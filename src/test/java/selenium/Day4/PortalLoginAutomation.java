package selenium.Day4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PortalLoginAutomation {

    public static void main(String[] args) throws InterruptedException {
        String rollNumber = requireEnvironmentVariable("MAYA_ROLL_NUMBER");
        String password = requireEnvironmentVariable("MAYA_PASSWORD");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://maya.adityauniversity.in/");
            driver.manage().window().maximize();
            driver.findElement(By.xpath("//a[.='Login']")).click();
            driver.findElement(By.name("roll_no")).sendKeys("23P31A05G5");
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys("K4242vinay@");
            driver.findElement(By.xpath("//button[text()='Sign in']")).click();
        } finally {
            driver.quit();
        }
    }

    private static String requireEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set the " + name + " environment variable before running this example.");
        }
        return value;
    }
}