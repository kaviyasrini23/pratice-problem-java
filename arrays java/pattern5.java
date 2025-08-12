class pattern5
{
    public static void main(String args [])
    { int n=5;
        for (int i=0;i<n;i++)
        {
            for (int j=0;j<n;j++)
            {
                if(i==0 || i==n-4|| j==0 || j==n-4)
                {
                   System.out.print("*");
                }
                else 
                {
                    System.out.println("");
                }
            }
            System.out.println();
        }
    }
}