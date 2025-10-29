import java.util.Scanner;

public class binary {
    public static void main(String[]args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter value here: ");
        int n = in.nextInt();
        System.out.print(convertToBinary(n));
    }
    
    public static String convertToBinary(int num) {
        String result = "";
        
        while (num > 0) {
           int remainder = num % 2;
           result = remainder + result;
            num = num/2;
        }
        return result;
    }
}