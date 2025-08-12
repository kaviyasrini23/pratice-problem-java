import java.util.*;

class p3 {
    static Scanner sc = new Scanner(System.in);

    public static boolean isanagram(String str1, String str2) {
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        str1 = new String(ch1);
        str2 = new String(ch2);

        if (str1.equals(str2)) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println("Enter String1:");
        String str1 = sc.nextLine();

        System.out.println("Enter String2:");
        String str2 = sc.nextLine();

        if (isanagram(str1, str2)) {
            System.out.println("Strings are anagrams");
        } else {
            System.out.println("Strings are not anagrams");
        }
    }
}
