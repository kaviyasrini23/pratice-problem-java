class a111{
    public static int addarrays(int [] a)
    {
        int sum = 0;
        for(int i=0 ; i<a.length ; i++)
        {
            sum += a[i];
        }
          return sum;
        }
        public static void main(String args [])
        {
            int []a = {10,20,30,40,50};
            System.out.println(java.util.Arrays.toString(a));
            int res = addarrays(a);

            System.out.println("total sum :" +res);
        }
    }
