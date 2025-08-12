
class ex4 {
    public static void main(String[] args) {
        // Store each line of the pattern in an array
        String[] pattern = {
            "   J    a   v     v  a",
            "   J   a a   v   v  a a",
            "J  J  aaaaa   V V  aaaaa",
            " JJ  a     a   V  a     a"
        };

        // Use a for loop to print each line
        for (int i = 0; i < pattern.length; i++) {
            System.out.println(pattern[i]);
        }
    }
}
