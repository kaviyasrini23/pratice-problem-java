import java.util.Arrays;
class minmax
{
    public static void  largestandsmallest (int []a)
    {
    int largest = Integer.MIN_VALUE;
    int smallest = Integer. MAX_VALUE;

    for(int i=0; i<a.length ;i++)
    {
        largest = Math.max(a[i],largest);
        smallest = Math.min(a[i],smallest);

    }
    System.out.println("largest value is :" + largest);
    System.out.println("smallest value is :" + smallest);

}
     public static void main (String args [])
     {
       
        int [] a ={55,77,4,2,3,4,5};
        
        largestandsmallest(a);
       
     }
}