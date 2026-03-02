import java.util.Scanner;

public class PalindromeChecker {

    // Method to reverse a string
    public static String reverseString(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println(" Palindrome Checker Program");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Remove spaces and convert to lowercase
        String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();

        String reversed = reverseString(cleanedInput);

        if (cleanedInput.equals(reversed)) {
            System.out.println(" It is a Palindrome ");
        } else {
            System.out.println("It is NOT a Palindrome ");
        }

        scanner.close();
    }
}