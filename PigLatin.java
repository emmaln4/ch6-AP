import java.util.Scanner;

public class PigLatin {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter sentence here: ");
        String msg = in.nextLine();

        String result = "";
        String word = "";

        for (int i = 0; i <= msg.length(); i++) {
            // End of a word (either at a space or at end of string)
            if (i == msg.length() || msg.charAt(i) == ' ') {
                if (word.length() > 2) {
                    result = result + word.substring(1) + word.charAt(0) + "ay";
                } else {
                    result = result + word;
                }

                if (i < msg.length()) {
                    result = result + " "; // add space between words
                }

                word = ""; // reset word for next one
            } else {
                // still building the word
                word = word + msg.charAt(i);
            }
        }

        System.out.println("Pig Latin: " + result);
    }
}
