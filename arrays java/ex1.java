/*Write a Java program that takes two numbers as input and displays the product of two numbers.
Test Data:
Input first number: 25
Input second number: 5
Expected Output :
25 x 5 = 125*/
import java.util.Scanner;
class ex1
{
    public static void main(String [] args)
    {
     Scanner sc = new Scanner(System.in);
     System.out.println("enter the first number:");
    int firstnum = sc.nextInt();
    System.out.println("enter the secound number:");
    int secoundnum=sc.nextInt();
    System.out.println( firstnum + "*" + secoundnum + "=" + firstnum*secoundnum);
    }
    
    }