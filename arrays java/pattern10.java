class pattern 
{
    public static void main(String [] args)
    {
        int i;
        int j;
        int k;
        int n=8;
        for (i=1;i<=n;i++)
        {
            for (k=1;k<=n-i;k++){
            System.out.println("*");
        }
        for(j=1;j<=n;j++){
        System.out.print(" ");
        }
       
        }
    }
}