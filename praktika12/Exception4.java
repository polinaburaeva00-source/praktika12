package praktika12;

import java.util.Scanner;

class CustomInputException extends Exception {
    public CustomInputException(String message) {
        super(message);
    }
}

public class Exception4 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer greater than 10: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            if (i <= 10) {
                throw new CustomInputException("Input must be greater than 10.");
            }
            System.out.println("Result: " + (2 / i));
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: not an integer.");
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } catch (CustomInputException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            myScanner.close();
            System.out.println("Scanner closed. Exiting the program.");
        }
    }

    public static void main(String[] args) {
        Exception4 example = new Exception4();
        example.exceptionDemo();
    }
}

