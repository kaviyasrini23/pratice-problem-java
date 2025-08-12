import java.util.Scanner;
class alpha 
{
    static int trailingzero(int n)
    {
        int res=0;
        int powOf5=5;

        while (n>=powOf5)
        {
        res += n/powOf5;
        powOf5 = powOf5*5;
    }
    return res;
}
public static void main(String [] args)
{
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Trailing zeros in " + n + "! = " + trailingzero(n));
}
}