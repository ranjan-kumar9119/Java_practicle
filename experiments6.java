import java.util.Scanner;

public class experiments6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read input strings
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        // If lengths are different, they cannot be anagrams
        if (s1.length() != s2.length()) {
            System.out.println("The strings are not anagrams.");
            return;
        }

        // Frequency array for 26 lowercase letters
        int[] count = new int[26];

        // Count characters of first string
        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i) - 'a']++;
        }

        // Subtract counts using second string
        for (int i = 0; i < s2.length(); i++) {
            count[s2.charAt(i) - 'a']--;
        }

        // Check if all counts are zero
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                System.out.println("The strings are not anagrams.");
                sc.close();
                return;
            }
        }

        // If all counts are zero
        System.out.println("The strings are anagrams.");
        sc.close();
    }
}
