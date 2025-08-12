/*class p2
{
    public static void main(String [] args)
    {
        String str ="lOvE";
        String uppercase = str.toUppercase();
        String lowercase = str.toLowercase();
        System.out.println(str);
        System.out.println(uppercase);
        System.out.println(lowercase);
    }
}*/
class P2 {
    public static void main(String[] args) {
        String str = "lOvE";

        String uppercase = str.toUpperCase();  // ✅ Correct method
        String lowercase = str.toLowerCase();  // ✅ Correct method

        System.out.println("Original: " + str);
        System.out.println("Uppercase: " + uppercase);
        System.out.println("Lowercase: " + lowercase);
    }
}
