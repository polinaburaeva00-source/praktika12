package praktika12;

import java.util.Scanner;

public class Exception3 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            System.out.println("Result: " + (2 / i));
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: not an integer.");
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            myScanner.close();
            System.out.println("Scanner closed. Exiting the program.");
        }
    }

    public static void main(String[] args) {
        Exception3 example = new Exception3();
        example.exceptionDemo();
    }
}
