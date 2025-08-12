import java.util.Arrays;

 class zigzag 
{
    public static int[]merge (int a[],int b [])
    {
        int m = 0, n = 0;
        int res [] = new int [a.length + b.length];

        for (int i =0; i<res.length; i++)
        {
            if(i % 2 == 0)
            { 
                res [i] = a[m++];
            }
            else {
                res [i] = b[n++];
            }
        }
            return res;
            }
            
   public static void main(String args[])
            {
                int [] a={10,66,77,99,78};
                int [] b={60,70,80,90,100};
                
               System.out.println("a:" + Arrays.toString(a));
               System.out.println("b:" + Arrays.toString(b));

               int [] result =merge(a,b);
                System.out.println("Merged Zigzag Array: " + Arrays.toString(result));
    
            }
        }

