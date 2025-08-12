import java.util.Arrays;
 class copy {
    public static int [] solve (int []a)
    {
        int [] res = new int[a.length];
        for(int i=0 ; i<a.length ; i++)
        {
            res [i] = a[i];
                    }
                    return res;
    }
    public static void main(String args [])
    {
        int [] a ={10,20,30,40,50};
        System.out.println("a:" + Arrays.toString(a));
        int [] x = solve(a);
        System.out.println("b:" + Arrays.toString(x));
    }
 }