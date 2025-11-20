package praktika12;

public class ThrowsDemo1 {
    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo1 demo = new ThrowsDemo1();
        try {
            demo.printMessage(null); // Вводим null
            demo.printMessage("ValidKey"); // Вводим корректное значение
        } catch (Exception e) {
            System.out.println("An exception was not caught: " + e.getMessage());
        }
    }
}

