package selenium.Day18;



import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener{

        // When test case starts
        public void onTestStart(ITestResult result) {
            System.out.println("Test Started");
        }

        // When test case passes
        public void onTestSuccess(ITestResult result) {
            System.out.println("Test Passed");
        }

        // When test case fails
        public void onTestFailure(ITestResult result) {
            System.out.println("Test Failed");
        }

        // When test case is skipped
        public void onTestSkipped(ITestResult result) {
            System.out.println("Test Skipped");
        }
}

