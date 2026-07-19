import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

// Custom Exception
class NegativeNumberException extends Exception {
    public NegativeNumberException(int number) {
        super("Error: Negative number found: " + number);
    }
}

public class experiments22 {

    public static void main(String[] args) {

        // You can change the file name or provide full/relative path
        String fileName = "numbers.txt";

        try {
            checkFileForNegativeNumbers(fileName);
            System.out.println("All numbers are non-negative.");
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found: " + fileName);
        }
        catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }
    }

    // Method to read file and check numbers
    public static void checkFileForNegativeNumbers(String fileName)
            throws FileNotFoundException, NegativeNumberException {

        File file = new File(fileName);
        Scanner sc = new Scanner(file);

        while (sc.hasNextInt()) {
            int num = sc.nextInt();
            if (num < 0) {
                sc.close();
                throw new NegativeNumberException(num);
            }
        }

        sc.close();
    }
}