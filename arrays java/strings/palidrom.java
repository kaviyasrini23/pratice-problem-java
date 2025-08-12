import java.util.Scanner;
class Palidrom {
    static Scanner sc = new Scanner(System.in);

    public static String reverse(String s) {
        String rev = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);  // correct index used here
            rev = ch + rev;
        }
        return rev;
    }

    public static boolean isPalindrome(String s) {
        String rev = reverse(s);
        System.out.println("Reverse: " + rev);
        return s.equalsIgnoreCase(rev);
    }

    public static void main(String[] args) {
        System.out.println("Enter string:");
        String str = sc.nextLine();

        if (isPalindrome(str)) {
            System.out.println("Palindrome string");
        } 
        else
         {
            System.out.println("Not a palindrome string");
        }
    }
}
