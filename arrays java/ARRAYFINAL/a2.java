class a2
{
    public static void main(String args[])
    {
        int a[] = new int[8]; // Increased array size to avoid exception
        System.out.println(a); // Will still print the memory reference
        System.out.println("size: " + a.length);
        
        a[3] = 45;
        a[7] = 28;
        
        System.out.println("element at a[3]: " + a[3]);
        System.out.println("element at a[7]: " + a[7]);
    }
}
