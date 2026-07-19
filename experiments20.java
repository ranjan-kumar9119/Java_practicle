import java.util.Scanner;

// Custom Exception
class WeakPasswordException extends Exception {
    public WeakPasswordException(String message) {
        super(message);
    }
}

public class experiments20 {

    // Method to validate password
    public static void validatePassword(String password) throws WeakPasswordException {

        if (password.length() < 8) {
            throw new WeakPasswordException("Password must be at least 8 characters long");
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else if (ch == '@' || ch == '#' || ch == '$' || ch == '%' || ch == '&' || ch == '*') {
                hasSpecial = true;
            }
        }

        if (!hasUpper) {
            throw new WeakPasswordException("Password must contain at least one uppercase letter");
        }
        if (!hasLower) {
            throw new WeakPasswordException("Password must contain at least one lowercase letter");
        }
        if (!hasDigit) {
            throw new WeakPasswordException("Password must contain at least one digit");
        }
        if (!hasSpecial) {
            throw new WeakPasswordException("Password must contain at least one special character");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            String password = sc.nextLine();

            try {
                validatePassword(password);
                System.out.println("Password is strong");
            } catch (WeakPasswordException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }

        sc.close();
    }
}
