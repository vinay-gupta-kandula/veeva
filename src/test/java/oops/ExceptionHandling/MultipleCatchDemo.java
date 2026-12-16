package oops.ExceptionHandling;


public class MultipleCatchDemo {

    public static void main(String[] args) {
        String value = "10";
        int[] numbers = {10, 20, 30};
        try {
            int index = Integer.parseInt(value);
            System.out.println(numbers[index]);
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }
    }
}
