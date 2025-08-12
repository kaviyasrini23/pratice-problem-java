import java.util.Scanner;
class lcm
{
    static int findlcm(int a,int b)
    {
       int res = Math.max(a, b);
        while (true)
        {
            if(res%a==0 && res%b==0)
            {
                break;
            }
            res++;
        }
        return res;
    }
    public static void main(String args [])
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the number1:" );
        int a= scan.nextInt();
        System.out.println("enter the number2");
        int b=scan.nextInt();
        System.out.println("findlcm is:");
        System.out.println(findlcm(a,b));
    }
}