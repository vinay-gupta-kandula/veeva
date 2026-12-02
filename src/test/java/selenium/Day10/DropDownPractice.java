package selenium.Day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownPractice {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/dropdown");
            driver.manage().window().maximize();

            Select dropdown = new Select(driver.findElement(By.id("dropdown")));
            dropdown.selectByVisibleText("Option 1");
            System.out.println("Selected option: "
                    + dropdown.getFirstSelectedOption().getText());
        } finally {
            driver.quit();
        }
    }
}
