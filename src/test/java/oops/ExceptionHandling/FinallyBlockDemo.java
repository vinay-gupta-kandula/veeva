package oops.ExceptionHandling;


public class FinallyBlockDemo {

    public static void main(String[] args) {

        int a = 20;
        int b = 0;
        try {
            System.out.println(a / b);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        finally {
            System.out.println("Program execution completed");
        }
    }
}
