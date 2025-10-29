import java.util.Scanner;

public class Palindrome {
    public static void main(String[]args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter sentence here: ");
        String input = in.nextLine();
        
        if (isPalindrome(input)) {
            System.out.print("this is a palindrome");
        } else {
            System.out.print("this isnt a palindrome");
        }
        
    }
    
    public static boolean isPalindrome(String str) {
        String nonletters = ",.:;()[]{}!@#$%^&* ";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            String ch = str.substring(i, i + 1).toLowerCase();
            if (!nonletters.contains(ch)) {
                result = result + ch;
            }
        
        }
        
        String reversed = "";
        for (int i = result.length()-1; i >= 0; i--) {
            reversed = reversed + result.charAt(i);
        }
        return result.equals(reversed);
    }
}