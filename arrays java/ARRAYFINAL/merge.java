import java.util.Arrays;
class merge {
   public static int[] merge(int a [],int b [])
    {
       int m=0 , n=0;

       int [] res = new int[a.length + b.length];
       for(int i = 0; i<res.length;i++)
       res[i] = a[i];
       {
        if (m<a.length)
        {
            res[i] = a[m++];
        }
   else if (n < b.length)
            {
                res[i] = b[n++];
            }
        }
            return res;
        }
        public static void main(String args [])
        {
            int []a = {10,20,30,40,50};
            int []b ={50,60,70,80,90};
            System.out.println("a:" + Arrays.toString(a));
            System.out.println("b:"  +Arrays.toString(b));
            int [] res = new int[a.length + b.length];
            System.out.println("merge arrays:" +Arrays.toString(res));
        }
       

    }
