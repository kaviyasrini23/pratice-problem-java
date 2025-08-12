import java.util.*;
  class a4
  {
    static Scanner sc = new Scanner(System.in);
    public static void main(String [] args)
    {
        System.out.println("\t\t\t\t enter the size");
        int size =sc.nextInt();
        int []a=new int[size];
        System.out.println("before :"+ Arrays.toString(a));
        for(int i =0;i<a.length;i++)
        {
            System.out.println("\t\t\t\t enter the element in a ["+i+"] :");
            a[i] = sc.nextInt();
        }
        System.out.println("After:" + Arrays.toString(a));
        }

    }
  