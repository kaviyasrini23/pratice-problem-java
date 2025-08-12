/*Write a Java program that takes a number as input and prints its multiplication table up to 10.
Test Data:
*/
import java.util.Scanner;
class ex3
{
    public static void main (String [] args )
    {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to print its multiplication table: ");
        int num = sc.nextInt();

        for (int i=0;i<=10;i++)
        {
        System.out.println(num+ "*" + i + "=" + (num*i));
        }
    }
    }
