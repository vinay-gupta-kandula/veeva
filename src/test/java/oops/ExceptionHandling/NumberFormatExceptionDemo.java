package oops.ExceptionHandling;

public class NumberFormatExceptionDemo {
    public static void main(String[] args) {

        String value = "Java123";
        try {
            int number = Integer.parseInt(value);
            System.out.println(number);
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
    }
}
