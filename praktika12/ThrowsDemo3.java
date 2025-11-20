package praktika12;

import java.util.Scanner;

public class ThrowsDemo3 {

    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        String key = "";
        boolean isValid = false;

        // Цикл для повторного запроса ввода ключа
        while (!isValid) {
            System.out.print("Enter a key: ");
            key = myScanner.next();
            try {
                printDetails(key);
                isValid = true;  // Если ввод корректный, выходим из цикла
            } catch (MyException e) {
                System.out.println("Caught an exception: " + e.getMessage());
                // Цикл продолжается, пользователь получит еще один шанс
            }
        }

        myScanner.close();
    }

    public void printDetails(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (MyException e) {
            throw e;  // Повторное выбрасывание исключения
        }
    }

    private String getDetails(String key) throws MyException {
        if (key.equals("")) {
            throw new MyException("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo3 demo = new ThrowsDemo3();
        demo.getKey();
    }
}
