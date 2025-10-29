public class ppap {
    public static void main(String[]args) {
        System.out.println(ppap("I have a pen, I have a apple."));
        System.out.println(ppap("I have a pen, I have a pineapple."));
    }

    public static String ppap (String str) {
        String result = "Uh!";
        int a = str.indexOf(",");
        int b = str.lastIndexOf("I have a ");
        
        String object1 = str.substring(9, a);
        String object2 = str.substring(b + 9, str.indexOf("."));
        
        return result + " " + object2 + " " + object1 + ".";
    }
}
