package selenium.Day10;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationsPractice {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/");
            System.out.println("Home page title: " + driver.getTitle());

            driver.navigate().to("https://the-internet.herokuapp.com/login");
            System.out.println("Login page title: " + driver.getTitle());

            driver.navigate().back();
            driver.navigate().forward();
            driver.navigate().refresh();
        } finally {
            driver.quit();
        }
    }
}