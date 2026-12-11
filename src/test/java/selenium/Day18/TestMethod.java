package selenium.Day18;


import org.testng.Assert;
import org.testng.annotations.Test;

public class TestMethod {

        @Test
        public void test1() {

            System.out.println("Login Test");

        }

        @Test
        public void test2() {

            System.out.println("Home Page Test");

            Assert.fail("Test Failed");

        }

        @Test
        public void test3() {

            System.out.println("Logout Test");

        }
    }


