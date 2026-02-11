import java.util.Scanner;

public class PalindromeChecker {
    
    public static boolean isPalindrome(String text) {
        
        String cleaned = text.toLowerCase().replaceAll("[^a-z0-9]", "");
        
   
        int left = 0;
        int right = cleaned.length() - 1;
        
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("        PALINDROME CHECKER");
        System.out.println("========================================");
        
        System.out.print("\nEnter a word or phrase: ");
        String input = scanner.nextLine();
        
        if (isPalindrome(input)) {
            System.out.println("\n \"" + input + "\" IS a palindrome!");
        } else {
            System.out.println("\n \"" + input + "\" is NOT a palindrome.");
        }
        
        scanner.close();
    }
}