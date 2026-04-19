import java.util.*;

public class ExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            int a, b;
            System.out.print("Enter two numbers: ");
            a = sc.nextInt();
            b = sc.nextInt();

            int result = a / b;
            System.out.println("Division Result: " + result);

            int arr[] = {10, 20, 30};
            System.out.println("Array Element: " + arr[5]);

        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero not allowed.");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");

        } catch (Exception e) {
            System.out.println("General Error: " + e);
        }
    }
}