import java.util.Arrays;

class array1 {
    public static void main(String args[]) {
        int a[] = new int[5]; 
        System.out.println(Arrays.toString(a));
        System.out.println("size: " + a.length);

        a[3] = 45;
        int b[] = new int[8];
        b[7] = 28; 

        System.out.println("element a[3]: " + a[3]);
        System.out.println("element b[7]: " + b[7]);
    }
}
