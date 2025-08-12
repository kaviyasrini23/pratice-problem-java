import java.util.*;
class primenumber
{
    public static boolean isprime(int number)
    {
        if( number <= 1)
        {
            return false;
        }
        for( int i =2; i< number ;i++)
        {
            if( number%i == 0)
            {
               return false;
            }
        }
        return true;
    }
            public static int addprime(int [] a)
            {
                int sum =0;
                for(int i=0;i<a.length;i++)
                {
                    if(isprime(a[i]))
                    {
                        sum += a[i];
                    }
                }
                    return sum;
                }
                public static void main(String args [])
                {
                    int [] a ={0,7,8,9,6};
                    System.out.println("a:" + Arrays.toString(a));
                    System.out.println("total prime sum :" + addprime(a));
                }
             }
                                                                                       