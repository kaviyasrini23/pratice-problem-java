import java.util.Scanner;
class string6 
{
static Scanner sc = new Scanner(System.in);
public static void main(String [] args)
{
    System.out.println("wife1:");
    String wife1 =sc.nextLine();
    System.out.println("wife2:");
    String wife2 = sc.nextLine();
    if(wife1.equals(wife2))
    {
        System.out.println("one wife");
    }
    else
    System.out.println("multiple wife");
}
}