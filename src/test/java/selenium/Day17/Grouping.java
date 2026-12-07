package selenium.Day17;

import org.testng.annotations.Test;

public class Grouping {
    @Test(groups="smoke")
    public void validLogin(){
        System.out.println("Login-smoke");
    }

    @Test(groups={"sanity","regression"})
    public void invalidLogin(){
        System.out.println("Login-regression");
    }
}
