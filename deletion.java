import java.util.Scanner;
public class deletion
{
    public static void main(String []args)
    {
        Scanner jn=new Scanner(System.in);
        int a[]=new int[50];
        System.out.println("ENTER 5 NUMBERS");
        int i,n=5;
        for(i=0;i<n;i++)
        {
            a[i]=jn.nextInt();
        }
         System.out.println("ENTER THE POSITION TO BE DELETED ");
          int p=jn.nextInt();
          for(i=p-1;i<=n-1;i++)
          {
              a[i]=a[i+1];
              
            }
            for(i=0;i<n-1;i++)
            {
             System.out.println(a[i]);
        }
    }
}