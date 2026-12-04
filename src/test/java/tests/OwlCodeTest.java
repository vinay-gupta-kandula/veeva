package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.OwlCodePage;

public class OwlCodeTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();

        pages.OwlCodePage t=new OwlCodePage(driver);
        driver.get("https://maya.adityauniversity.in/");
        driver.manage().window().maximize();
        t.login();
        t.username("23P31A05G5");
        t.pass("@");
        t.siginclick();
        t.owlcodeclick();
        t.practiceclick();
        t.course();




    }
}
