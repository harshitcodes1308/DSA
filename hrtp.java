class hrtp
{
    public static void main(String args[])
    {
        int n=10;
        for(int i=1;i<=n;i++)
        {
           if(i==1||i==2||i==n)
           {
                for(int j=1;j<=i;j++)
                System.out.print("*");
           }
           else
           {
               //middle rows
               //1*
               System.out.print("*");
               //(row-2)sp
               for(int j=1;j<=(i-2);j++)
               System.out.print(" ");
               //1*
               System.out.print("*");
           }
           System.out.println();
                }
    }
}