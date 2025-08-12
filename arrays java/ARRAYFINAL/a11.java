import java.util.Arrays;
class a11
{
    public static int solve( int number)
       {
        int sum = 0;
        for( int i=1; i<=number; i++)
        {
            sum += i;

        }
        return sum;
       }

    public static void main (String args [])
    {
        int [] a= {10,5,4,0,5};
       

        for(int i = 0;i<a.length;i++)
            {
                a[i] = solve(a[i]); 
                }    
        System.out.println(Arrays.toString(a));
        }
       
       } 
