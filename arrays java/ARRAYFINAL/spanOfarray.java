import java.util.Arrays;

class SpanOfArray {
    static int spanOfArray(int[] a) {
        int max = a[0];
        int min = a[0];

        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
            if (a[i] < min) {
                min = a[i];
            }
        }

        return max - min; // Span is max - min
    }

    public static void main(String[] args) {
        int[] a = {33, 44, 66, 12, 67, 89, 23};

        System.out.println("Array: " + Arrays.toString(a));
        int span = spanOfArray(a);
        System.out.println("Span of array: " + span);
    }
}