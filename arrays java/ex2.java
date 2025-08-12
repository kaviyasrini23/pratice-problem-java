/*Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of two numbers.
Test Data:
Input first number: 125
Input second number: 24
Expected Output :
125 + 24 = 149
125 - 24 = 101
125 x 24 = 3000
125 / 24 = 5
125 mod 24 = 5*/
import java.util.Scanner;
class ex2
{
    public static void main(String []args)
    {
 Scanner sc = new Scanner(System.in);
     System.out.println("enter the first number:");
    int firstnum = sc.nextInt();
    System.out.println("enter the secound number:");
    int secoundnum=sc.nextInt();
    System.out.println( firstnum + "+" + secoundnum + "=" + (firstnum + secoundnum));
    System.out.println( firstnum + "-" + secoundnum + "=" + (firstnum - secoundnum));
    System.out.println( firstnum + "*" + secoundnum + "=" + (firstnum * secoundnum));
    System.out.println( firstnum + "/" + secoundnum + "=" + (firstnum / secoundnum));
    System.out.println( firstnum + "mod" + secoundnum + "=" + (firstnum % secoundnum));
    }
} 
   
   